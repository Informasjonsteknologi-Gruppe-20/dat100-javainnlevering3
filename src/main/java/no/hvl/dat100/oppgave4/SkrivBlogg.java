package no.hvl.dat100.oppgave4;

import java.io.*;

import no.hvl.dat100.common.TODO;
import no.hvl.dat100.oppgave1.Innlegg;
import no.hvl.dat100.oppgave3.*;

public class SkrivBlogg {

	public static boolean skriv(Blogg samling, String mappe, String filnavn) {
		File file = new File(mappe+filnavn);
		if(!file.exists()){
			try {
				if(!file.createNewFile()) return false;
			}catch (IOException e){
				return false;
			}
		}

		try(PrintWriter writer = new PrintWriter(file)) {
//			writer.println(samling.getAntall());
//			for(Innlegg innlegg : samling.getAlleInnlegg())
//				writer.print(innlegg);
			writer.println(samling);
			return true;
		} catch (FileNotFoundException e){
			return false;
		}
	}
}
