package no.hvl.dat100.oppgave3;

import no.hvl.dat100.common.TODO;
import no.hvl.dat100.oppgave1.*;
import no.hvl.dat100.oppgave2.Tekst;

import java.util.Arrays;
import java.util.Objects;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class Blogg {

	// TODO: objektvariable
	private Innlegg[] innleggtabell;
	private int nesteLedig;

	public Blogg() {
		innleggtabell = new Innlegg[20];
		nesteLedig = 0;
	}

	public Blogg(int lengde) {
		innleggtabell = new Innlegg[lengde];
		nesteLedig = 0;
	}

	public int getAntall() {
		return (int)Stream.of(innleggtabell).filter(Objects::nonNull).count();
	}
	
	public Innlegg[] getSamling() {
		return innleggtabell;
	}

	public Innlegg[] getAlleInnlegg(){
		return Stream.of(innleggtabell).filter(Objects::nonNull).toArray(Innlegg[]::new);
	}

	public int finnInnlegg(Innlegg innlegg) {
		for(int index = 0; index < innleggtabell.length;index++){
			Innlegg element = innleggtabell[index];
			if(element != null && element.getId() == innlegg.getId()) return index;
		}
		return -1;
	}

	public boolean finnes(Innlegg innlegg) {
		return Stream.of(innleggtabell).anyMatch(innlegg::erLik);
	}

	public boolean ledigPlass() {
		return Stream.of(innleggtabell).anyMatch(Objects::isNull);
	}
	
	public boolean leggTil(Innlegg innlegg) {
		if (finnes(innlegg)) return false;
		for(int index = 0; index < innleggtabell.length;index++){
			if(innleggtabell[index] == null) {
				innleggtabell[index] = innlegg;
				return true;
			}
		}
		return false;
	}


	public String toString() {
        return getAntall() + "\n" + Stream.of(getSamling()).map(Objects::toString).collect(Collectors.joining());
	}


	// valgfrie oppgaver nedenfor
	
	public void utvid() {
		Innlegg[] newArray = new Innlegg[innleggtabell.length * 2];
		Innlegg[] oldeElements = getSamling();
		System.arraycopy(oldeElements,0,newArray,0,oldeElements.length);
		innleggtabell = newArray;
	}
	
	public boolean leggTilUtvid(Innlegg innlegg) {
		if(!ledigPlass()) utvid();
		return leggTil(innlegg);
	}
	
	public boolean slett(Innlegg innlegg) {
		if(!finnes(innlegg)) return false;
		innleggtabell[finnInnlegg(innlegg)] = null;
		return true;

	}
	
	public int[] search(String keyword) {
		return Stream.of(innleggtabell)
				.filter(innlegg->innlegg instanceof Tekst tekst && tekst.getTekst().contains(keyword))
				.mapToInt(Innlegg::getId).toArray();
	}
}