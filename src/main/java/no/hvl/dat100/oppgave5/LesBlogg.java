package no.hvl.dat100.oppgave5;

import java.io.*;
import java.util.InputMismatchException;
import java.util.Objects;
import java.util.Scanner;

import no.hvl.dat100.common.TODO;
import no.hvl.dat100.oppgave1.*;
import no.hvl.dat100.oppgave2.*;
import no.hvl.dat100.oppgave3.*;

import javax.swing.JOptionPane;

public class LesBlogg {

	private static String TEKST = "TEKST";
	private static String BILDE = "BILDE";

	public static Blogg les(String mappe, String filnavn) {

		File file = new File(mappe+filnavn);
		try(Scanner reader = new Scanner(file)){
			int size = reader.nextInt();
			Blogg blogg = new Blogg(size);

			while (reader.hasNext()){
				String type = reader.next();

				// Les in data
				int id = reader.nextInt();

				// skip newline
				reader.nextLine();

				String bruker = reader.nextLine();
				String dato = reader.next();
				int likes = reader.nextInt();

				// Skip newline
				reader.nextLine();

				String tekst = reader.nextLine();

				if(Objects.equals(type, "TEKST")){
					blogg.leggTil(new Tekst(id,bruker,dato,likes,tekst));
				}
				if(Objects.equals(type, "BILDE")){
					String url = reader.next();
					blogg.leggTil(new Bilde(id,bruker,dato,likes,tekst,url));
				}
			}
			return blogg;
		}catch (IOException | InputMismatchException e){
			System.out.println("Input mismatch");
			return null;
		}
	}
}
