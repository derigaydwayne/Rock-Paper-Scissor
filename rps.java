
package demm;
import java.util.Random;
import java.util.Scanner;

public class rps {
	static Scanner input = new Scanner(System.in);
    public static final String reset = "\u001B[0m";
    public static final String bold = "\u001B[1m";
    public static final String blacktext = "\u001B[30m";
	public static final String greentext = "\u001B[32m";
	public static final String blackbg= "\u001B[40m";
    public static final String greenbg = "\u001B[42m";
    
	static String winner;
	static String winner1;
	static String draw;
	
	public static void main (String[] args) throws InterruptedException {
		System.out.println(greentext+blackbg);
		
		System.out.print("																																																\r\n"+
				"																																																\r\n"+
				"																																																\r\n"+
				"																																																\r\n"+
				"																																																\r\n"+
				"																																																\r\n"+
				"																																																\r\n"+
				"																																																\r\n"+
				"																																																\r\n"+
				"																																																\r\n"+
				"																																																\r\n"+
				"																																																\r\n"+
				"																																																\r\n"+
				"																																																\r\n"+
				"																																																\r\n"+
				"																																																\r\n"+
				"																																																\r\n"+
				"																																																\r\n"+
				"																																																\r\n"+
				"\t\t\t\t\t\t\t\t\t" + "                                                      																																	\r\n"+
				"\t\t\t\t\t\t\t\t\t" + "|----------------------RPS-GAME----------------------|																																	\r\n"+
				"\t\t\t\t\t\t\t\t\t" + "|Starting..");
		for (int y1 = 1 ; y1 <= 21 ; y1++) {
			System.out.print(" /");
			Thread.sleep(100);
		}
		System.out.print("|																																						\r\n");
		System.out.print(
				"\t\t\t\t\t\t\t\t\t" + "|----------------------------------------------------|																															\r\n"+
				"																																																\r\n"+
				"																																																\r\n"+
				"																																																\r\n"+
				"																																																\r\n"+
				"																																																\r\n"+
				"																																																\r\n"+
				"																																																\r\n"+
				"																																																\r\n"+
				"																																																\r\n"+
				"																																																\r\n"+
				"																																																\r\n"+
				"																																																\r\n"+
			"																																																\r\n"+
			"																																																\r\n"+
			"																																																\r\n"+
			"																																																\r\n"+
			"																																																\r\n"+
			"																																																\r\n"+
			"																																																\r\n");
		Thread.sleep(2500);
		char option;
		do {
			//do block if input != option
			do {
				
				for (int y1 = 1 ; y1 <= 40 ; y1++) {
					System.out.println("\r\n");
					}
				
				System.out.println(greentext+blackbg);
				for(int q = 0 ; q <= 18 ; q++){
					System.out.print("																																																\r\n");
				}
				System.out.println(
						"\t\t\t\t\t\t\t\t\t\t\t" + "|---------RPS-GAME---------|																								\r\n"+
						"\t\t\t\t\t\t\t\t\t\t\t" + "|                          |																								\r\n"+
						"\t\t\t\t\t\t\t\t\t\t\t" + "|          {P}LAY          |																								\r\n"+
						"\t\t\t\t\t\t\t\t\t\t\t" + "|          {A}BOUT         |																								\r\n"+
						"\t\t\t\t\t\t\t\t\t\t\t" + "|          {E}XIT          |																								\r\n"+
						"\t\t\t\t\t\t\t\t\t\t\t" + "|                          |																								\r\n"+
						"\t\t\t\t\t\t\t\t\t\t\t" + "|--------------------------|																								");
				for(int q = 0 ; q <= 18 ; q++){
					System.out.print("																																																\r\n");
				}
				option = input.next().toUpperCase().charAt(0);
				
				for (int y1 = 1 ; y1 <= 40 ; y1++) {
					System.out.println("\r\n");
					}
			
				//game
				if(option == 'P') {
					
					for(int q = 0 ; q <= 17 ; q++){
						System.out.print("																																																\r\n");
					}
					System.out.println(
							"\t\t\t\t\t\t\t\t\t\t\t" + "|---------RPS-GAME---------|																								\r\n"+
							"\t\t\t\t\t\t\t\t\t\t\t" + "|                          |																								\r\n"+
							"\t\t\t\t\t\t\t\t\t\t\t" + "|   {TYPE ANY TO RETURN}   |																								\r\n"+
							"\t\t\t\t\t\t\t\t\t\t\t" + "|                          |																								\r\n"+
							"\t\t\t\t\t\t\t\t\t\t\t" + "|    PLAYER VS {P}LAYER    |																								\r\n"+
							"\t\t\t\t\t\t\t\t\t\t\t" + "|                          |																								\r\n"+
							"\t\t\t\t\t\t\t\t\t\t\t" + "|   PLAYER VS {C}OMPUTER   |																								\r\n"+
							"\t\t\t\t\t\t\t\t\t\t\t" + "|                          |																								\r\n"+
							"\t\t\t\t\t\t\t\t\t\t\t" + "|--------------------------|																								");
					for(int q = 0 ; q <= 17 ; q++){
						System.out.print("																																																\r\n");
					}
					
					option = input.next().toUpperCase().charAt(0);
				
					//player vs player
					if (option == 'P') {
						
						for (int i = 1 ; i <= 40 ; i++) {
							System.out.println("\r\n");
						}
						
						System.out.print(greentext+blackbg);
						System.out.print(start);
						
						for (int y1 = 1 ; y1 <= 21 ; y1++) {
							System.out.print(" /");
							Thread.sleep(100);
						}
						
						System.out.print("|																																						");
						System.out.println("\r\n\t\t\t\t\t\t\t\t\t" + "|---------------------2-PLAYERS----------------------|																																	");
						System.out.print(start1);
						
						Thread.sleep(750);
						
						option = input.next().toUpperCase().charAt(0);
						if(option == 'S') {
							
							//do block of codes if option == {'A'}gain
							do {
						
								for (int i = 1 ; i <= 40 ; i++) {
									System.out.println("\r\n");
								}
	
									int wp1 = 0;
									int wp2 = 0;
					
									//number of round/s
									System.out.print(greentext+blackbg);
									
									//print static String "round"
									System.out.println(round);
									
									int rounds = input.nextInt();
									
									int i1 = 0;
									
									//redo block for a number of rounds
									do{
										
										for (int y1 = 1 ; y1 <= 40 ; y1++) {
											System.out.println("\r\n");
										}
						
										//display number of round/s
										i1++;
										for(int q = 0 ; q <= 18 ; q++){
											System.out.print("																																																\r\n");
										}
										System.out.println(
												"\t\t\t\t\t\t\t\t\t\t\t" + "|---------RPS-GAME---------|																								\r\n"+
												"\t\t\t\t\t\t\t\t\t\t\t" + "                          																									\r\n"+
												"\t\t\t\t\t\t\t\t\t\t\t" + "          ROUND "+i1+"        																								\r\n"+
												"\t\t\t\t\t\t\t\t\t\t\t" + "                            																								\r\n"+
												"\t\t\t\t\t\t\t\t\t\t\t" + "|--------------------------|																								");
										for(int q = 0 ; q <= 18 ; q++){
											System.out.print("																																																\r\n");
										}
										
										Thread.sleep(2000);
										
										for (int y11 = 1 ; y11 <= 40 ; y11++) {
											System.out.println("\r\n");
										}
										
										//player 1 weapons
										for(int q = 0 ; q <= 16 ; q++){
											System.out.print("																																																\r\n");
										}
										System.out.println(
												"\t\t\t\t\t\t\t\t\t\t\t" + "|---------RPS-GAME---------|																								\r\n"+
												"\t\t\t\t\t\t\t\t\t\t\t" + "|                          |																								\r\n"+
												"\t\t\t\t\t\t\t\t\t\t\t" + "|         Player 1         |																								\r\n"+
												"\t\t\t\t\t\t\t\t\t\t\t" + "|     PICK YOUR WEAPON     |																								\r\n"+
												"\t\t\t\t\t\t\t\t\t\t\t" + "|        {R}OCK            |																								\r\n"+
												"\t\t\t\t\t\t\t\t\t\t\t" + "|        {P}APER           |																								\r\n"+
												"\t\t\t\t\t\t\t\t\t\t\t" + "|        {S}CISSORS        |																								\r\n"+
												"\t\t\t\t\t\t\t\t\t\t\t" + "|                          |																								\r\n"+
												"\t\t\t\t\t\t\t\t\t\t\t" + "|--------------------------|																								");
										for(int q = 0 ; q <= 16 ; q++){
											System.out.print("																																																\r\n");
										}
										
										char w1 = input.next().toUpperCase().charAt(0);
										
										for (int y111 = 1 ; y111 <= 40 ; y111++) {
											System.out.println("\r\n");
										}
										
										//player 2 weapons
										for(int q = 0 ; q <= 16 ; q++){
											System.out.print("																																																\r\n");
										}
										System.out.println(
												"\t\t\t\t\t\t\t\t\t\t\t" + "|---------RPS-GAME---------|																								\r\n"+
												"\t\t\t\t\t\t\t\t\t\t\t" + "|                          |																								\r\n"+
												"\t\t\t\t\t\t\t\t\t\t\t" + "|         Player 2         |																								\r\n"+
												"\t\t\t\t\t\t\t\t\t\t\t" + "|     PICK YOUR WEAPON     |																								\r\n"+
												"\t\t\t\t\t\t\t\t\t\t\t" + "|        {R}OCK            |																								\r\n"+
												"\t\t\t\t\t\t\t\t\t\t\t" + "|        {P}APER           |																								\r\n"+
												"\t\t\t\t\t\t\t\t\t\t\t" + "|        {S}CISSORS        |																								\r\n"+
												"\t\t\t\t\t\t\t\t\t\t\t" + "|                          |																								\r\n"+
												"\t\t\t\t\t\t\t\t\t\t\t" + "|--------------------------|																								");
										for(int q = 0 ; q <= 16 ; q++){
											System.out.print("																																																\r\n");
										}
										char w2 = input.next().toUpperCase().charAt(0);
										
										for (int y1111 = 1 ; y1111 <= 40 ; y1111++) {
											System.out.println("\r\n");
										}
										
										//player 1 wins
										if ((w1 == 'R' && w2 == 'S') || (w1 == 'P' && w2 == 'R') || (w1 == 'S' && w2 == 'P')) {
											wp1++;
											for(int q = 0 ; q <= 16 ; q++){
												System.out.print("																																																\r\n");
											}
											System.out.println(
													"\t\t\t\t\t\t\t\t\t\t\t" + "|---------RPS-GAME---------|																								\r\n"+
													"\t\t\t\t\t\t\t\t\t\t\t" + "                           																									\r\n"+
													"\t\t\t\t\t\t\t\t\t\t\t" + "      "+greenbg+blacktext+bold+" Player 1 Wins "+reset+greentext+blackbg+"       																								\r\n"+
													"\t\t\t\t\t\t\t\t\t\t\t" + " Player 1: "+wp1+" Player 2: "+wp2+"  																									\r\n"+
													"\t\t\t\t\t\t\t\t\t\t\t" + "                           																									\r\n"+
													"\t\t\t\t\t\t\t\t\t\t\t" + "                           																									\r\n"+
													"\t\t\t\t\t\t\t\t\t\t\t" + "|--------------------------|																								");
											for(int q = 0 ; q <= 16 ; q++){
												System.out.print("																																																\r\n");
											}
										}
										
										//player 2 wins
										else if ((w2 == 'R' && w1 == 'S') || (w2 == 'P' && w1 == 'R') || (w2 == 'S' && w1 == 'P')) {
											wp2++;
											for(int q = 0 ; q <= 16 ; q++){
												System.out.print("																																																\r\n");
											}
											System.out.println("\t\t\t\t\t\t\t\t\t\t\t" + "|---------RPS-GAME---------|																								\r\n"+
													"\t\t\t\t\t\t\t\t\t\t\t" + "                           																									\r\n"+
													"\t\t\t\t\t\t\t\t\t\t\t" + "      "+greenbg+blacktext+bold+" Player 2 Wins "+reset+greentext+blackbg+"       																								\r\n"+
													"\t\t\t\t\t\t\t\t\t\t\t" + " Player 1: "+wp1+" Player 2: "+wp2+"  																									\r\n"+
													"\t\t\t\t\t\t\t\t\t\t\t" + "                           																									\r\n"+
													"\t\t\t\t\t\t\t\t\t\t\t" + "                           																									\r\n"+
													"\t\t\t\t\t\t\t\t\t\t\t" + "|--------------------------|																								");
											for(int q = 0 ; q <= 16 ; q++){
												System.out.print("																																																\r\n");
											}
										}
										
										//draw
										else if (w1 == w2) {
											for(int q = 0 ; q <= 16 ; q++){
												System.out.print("																																																\r\n");
											}
											System.out.println(
													"\t\t\t\t\t\t\t\t\t\t\t" + "|---------RPS-GAME---------|																								\r\n"+
													"\t\t\t\t\t\t\t\t\t\t\t" + "                           																									\r\n"+
													"\t\t\t\t\t\t\t\t\t\t\t" + "      "+greenbg+blacktext+bold+" Its a Draw... "+reset+greentext+blackbg+"       																								\r\n"+
													"\t\t\t\t\t\t\t\t\t\t\t" + " Player 1: "+wp1+" Player 2: "+wp2+"  																									\r\n"+
													"\t\t\t\t\t\t\t\t\t\t\t" + "                           																									\r\n"+
													"\t\t\t\t\t\t\t\t\t\t\t" + "                           																									\r\n"+
													"\t\t\t\t\t\t\t\t\t\t\t" + "|--------------------------|																								");
											for(int q = 0 ; q <= 16 ; q++){
												System.out.print("																																																\r\n");
											}
										}
										
										//wrong input
										else {
											for(int q = 0 ; q <= 16 ; q++){
												System.out.print("																																																\r\n");
											}
											System.out.println(
													"\t\t\t\t\t\t\t\t\t\t\t" + "|---------RPS-GAME---------|																								\r\n"+
													"\t\t\t\t\t\t\t\t\t\t\t" + "                           																									\r\n"+
													"\t\t\t\t\t\t\t\t\t\t\t" + "        Wrong Input         																								\r\n"+
													"\t\t\t\t\t\t\t\t\t\t\t" + "         Try Again          																								\r\n"+
													"\t\t\t\t\t\t\t\t\t\t\t" + "                           																									\r\n"+
													"\t\t\t\t\t\t\t\t\t\t\t" + "|--------------------------|																								");
											for(int q = 0 ; q <= 16 ; q++){
												System.out.print("																																																\r\n");
											}
										}
										
										Thread.sleep(1750);
										
										for (int c = 1 ; c <= 40 ; c++) {
											System.out.println("\r\n");
										}
										
									}while(i1 != rounds);
									
									if (wp1 > wp2) {
										winner = "  Player 1!  ";
									}
									else if (wp1 < wp2) {
										winner = "  Player 2!  ";
									}
									else if (wp1 == wp2) {
										winner = " It is a Draw ";
									}
									
									System.out.print(greentext+blackbg);
									for(int q = 0 ; q <= 16 ; q++){
										System.out.print("																																																\r\n");
									}
									System.out.println(
											"\t\t\t\t\t\t\t\t\t\t\t" + "|---------RPS-GAME---------|																								\r\n"+
											"\t\t\t\t\t\t\t\t\t\t\t" + "                           																									\r\n"+
											"\t\t\t\t\t\t\t\t\t\t\t" + "    Ultimate Winner is...   																								\r\n"+
											"\t\t\t\t\t\t\t\t\t\t\t" + "        "+greenbg+blacktext+bold+ winner +reset+greentext+blackbg+"       																								\r\n"+
											"\t\t\t\t\t\t\t\t\t\t\t" + "      Player 1: "+wp1+"       																								\r\n"+
											"\t\t\t\t\t\t\t\t\t\t\t" + "      Player 2: "+wp2+"       																								\r\n"+
											"\t\t\t\t\t\t\t\t\t\t\t" + "                           																									\r\n"+
											"\t\t\t\t\t\t\t\t\t\t\t" + "          {A}GAIN            																								\r\n"+
											"\t\t\t\t\t\t\t\t\t\t\t" + "           {E}XIT           																								\r\n"+
											"\t\t\t\t\t\t\t\t\t\t\t" + "    {TYPE ANY TO RETURN}    																								\r\n"+
											"\t\t\t\t\t\t\t\t\t\t\t" + "                           																									\r\n"+
											"\t\t\t\t\t\t\t\t\t\t\t" + "|--------------------------|																								");
									for(int q = 0 ; q <= 16 ; q++){
										System.out.print("																																																\r\n");
									}
									option = input.next().toUpperCase().charAt(0);
									
								}while(option == 'A');
							}
	
						//return
						else {
							continue;
						}
					}
					
					//player vs computer
					else if (option == 'C') {
	
							for (int y111 = 1 ; y111 <= 40 ; y111++) {
								System.out.println("\r\n");
							}
							
						System.out.print(greentext+blackbg);
						
						System.out.print(start);
						
						for (int y1 = 1 ; y1 <= 21 ; y1++) {
							System.out.print(" /");
							Thread.sleep(100);
						}
						System.out.print("|																																						\r\n");
						System.out.println("\t\t\t\t\t\t\t\t\t" + "|----------------------COMPUTER----------------------|																																	");
						System.out.println(start1);
						
						Thread.sleep(750);
						
						option = input.next().toUpperCase().charAt(0);
						if(option == 'S') {
	
							//do block if option == {'A'}gain
							do {
									
							for (int i = 1 ; i <= 40 ; i++) {
								System.out.println("\r\n");
							}
			
							int wp = 0;
							int wc = 0;
			
							//number of round/s
							System.out.print(greentext+blackbg);
							
							//print static String "round"
							System.out.println(round);
							
							int rounds = input.nextInt();
							
							int i1 = 0;
							
							//do block for a number of rounds
							do{
								for (int y1 = 1 ; y1 <= 40 ; y1++) {
									System.out.println("\r\n");
								}
								
								//display number of round/s
								i1++;
								for(int q = 0 ; q <= 18 ; q++){
									System.out.print("																																																\r\n");
								}
								System.out.println(
										"\t\t\t\t\t\t\t\t\t\t\t" + "|---------RPS-GAME---------|																								\r\n"+
										"\t\t\t\t\t\t\t\t\t\t\t" + "                          																									\r\n"+
										"\t\t\t\t\t\t\t\t\t\t\t" + "          ROUND "+i1+"        																								\r\n"+
										"\t\t\t\t\t\t\t\t\t\t\t" + "                            																								\r\n"+
										"\t\t\t\t\t\t\t\t\t\t\t" + "|--------------------------|																								");
								for(int q = 0 ; q <= 18 ; q++){
									System.out.print("																																																\r\n");
								}
								Thread.sleep(2000);
								
								for (int y11 = 1 ; y11 <= 40 ; y11++) {
									System.out.println("\r\n");
								}
								
								//player 1 weapons
								for(int q = 0 ; q <= 16 ; q++){
									System.out.print("																																																\r\n");
								}
								System.out.println("\t\t\t\t\t\t\t\t\t\t\t" + "|---------RPS-GAME---------|																								\r\n"+
												"\t\t\t\t\t\t\t\t\t\t\t" + "|                          |																								\r\n"+
												"\t\t\t\t\t\t\t\t\t\t\t" + "|         Player 1         |																								\r\n"+
												"\t\t\t\t\t\t\t\t\t\t\t" + "|     PICK YOUR WEAPON     |																								\r\n"+
												"\t\t\t\t\t\t\t\t\t\t\t" + "|        {R}OCK            |																								\r\n"+
												"\t\t\t\t\t\t\t\t\t\t\t" + "|        {P}APER           |																								\r\n"+
												"\t\t\t\t\t\t\t\t\t\t\t" + "|        {S}CISSORS        |																								\r\n"+
												"\t\t\t\t\t\t\t\t\t\t\t" + "|                          |																								\r\n"+
												"\t\t\t\t\t\t\t\t\t\t\t" + "|--------------------------|																								");
								for(int q = 0 ; q <= 16 ; q++){
									System.out.print("																																																\r\n");
								}
								
								char pw = input.next().toUpperCase().charAt(0);
								
								for (int y = 1 ; y <= 40 ; y++) {
									System.out.println("\r\n");
								}
								
	
		                        Random random = new Random();
								int computer = random.nextInt(3);
		                        char cw = (computer == 0) ? 'R' : (computer == 1) ? 'P' : 'S';
		                        
		                        //player 1 wins
								if ((pw == 'R' && cw == 'S') || (pw == 'P' && cw == 'R') || (pw == 'S' && cw == 'P')) {
									wp++;
									for(int q = 0 ; q <= 18 ; q++){
										System.out.print("																																																\r\n");
									}
									System.out.println(
											"\t\t\t\t\t\t\t\t\t\t\t" + "|---------RPS-GAME---------|																								\r\n"+
											"\t\t\t\t\t\t\t\t\t\t\t" + "                           																									\r\n"+
											"\t\t\t\t\t\t\t\t\t\t\t" + "      "+greenbg+blacktext+bold+" Player 1 Wins "+reset+greentext+blackbg+"       																								\r\n"+
											"\t\t\t\t\t\t\t\t\t\t\t" + " Player 1: "+wp+" Computer: "+wc+"  																									\r\n"+
											"\t\t\t\t\t\t\t\t\t\t\t" + "                           																									\r\n"+
											"\t\t\t\t\t\t\t\t\t\t\t" + "                           																									\r\n"+
											"\t\t\t\t\t\t\t\t\t\t\t" + "|--------------------------|																								");
									for(int q = 0 ; q <= 18 ; q++){
										System.out.print("																																																\r\n");
									}	
								}
								
								//draw
								else if (pw == cw) {
									for(int q = 0 ; q <= 18 ; q++){
										System.out.print("																																																\r\n");
									}
									System.out.println("\t\t\t\t\t\t\t\t\t\t\t" + "|---------RPS-GAME---------|																								\r\n"+
											"\t\t\t\t\t\t\t\t\t\t\t" + "                           																									\r\n"+
											"\t\t\t\t\t\t\t\t\t\t\t" + "      "+greenbg+blacktext+bold+" Its a Draw... "+reset+greentext+blackbg+"       																								\r\n"+
											"\t\t\t\t\t\t\t\t\t\t\t" + " Player 1: "+wp+" Computer: "+wc+"  																									\r\n"+
											"\t\t\t\t\t\t\t\t\t\t\t" + "                           																									\r\n"+
											"\t\t\t\t\t\t\t\t\t\t\t" + "                           																									\r\n"+
											"\t\t\t\t\t\t\t\t\t\t\t" + "|--------------------------|																								");
									for(int q = 0 ; q <= 18 ; q++){
										System.out.print("																																																\r\n");
									}	
								}
								
								//wrong input
								else if (pw != 'R' && pw != 'P' && pw != 'S') {
									for(int q = 0 ; q <= 18 ; q++){
										System.out.print("																																																\r\n");
									}
									System.out.println(
											"\t\t\t\t\t\t\t\t\t\t\t" + "|---------RPS-GAME---------|																								\r\n"+
											"\t\t\t\t\t\t\t\t\t\t\t" + "                           																									\r\n"+
											"\t\t\t\t\t\t\t\t\t\t\t" + "        Wrong Input         																								\r\n"+
											"\t\t\t\t\t\t\t\t\t\t\t" + "         Try Again          																								\r\n"+
											"\t\t\t\t\t\t\t\t\t\t\t" + "                           																									\r\n"+
											"\t\t\t\t\t\t\t\t\t\t\t" + "|--------------------------|																								");
									for(int q = 0 ; q <= 18 ; q++){
										System.out.print("																																																\r\n");
									}
								}
								//computer wins
								else {
									wc++;
									for(int q = 0 ; q <= 18 ; q++){
										System.out.print("																																																\r\n");
									}
									System.out.println(
											"\t\t\t\t\t\t\t\t\t\t\t" + "|---------RPS-GAME---------|																								\r\n"+
											"\t\t\t\t\t\t\t\t\t\t\t" + "                           																									\r\n"+
											"\t\t\t\t\t\t\t\t\t\t\t" + "      "+greenbg+blacktext+bold+" Computer Wins "+reset+greentext+blackbg+"       																								\r\n"+
											"\t\t\t\t\t\t\t\t\t\t\t" + " Player 1: "+wp+" Computer: "+wc+"  																									\r\n"+
											"\t\t\t\t\t\t\t\t\t\t\t" + "                           																									\r\n"+
											"\t\t\t\t\t\t\t\t\t\t\t" + "                           																									\r\n"+
											"\t\t\t\t\t\t\t\t\t\t\t" + "|--------------------------|																								");
									for(int q = 0 ; q <= 18 ; q++){
										System.out.print("																																																\r\n");
									}
								}
								
								Thread.sleep(1750);
								
								for (int c = 1 ; c <= 40 ; c++) {
									System.out.println("\r\n");
								}
								
							}while(i1 != rounds);
							
							if (wp > wc) {
								winner = "  Player 1!  ";
							}
							else if (wp < wc) {
								winner = "  Computer!  ";
							}
							else if (wp == wc) {
								winner = " It is a Draw ";
							}
							
								System.out.print(greentext+blackbg);
								for(int q = 0 ; q <= 14 ; q++){
									System.out.print("																																																\r\n");
								}
								System.out.println(
										"\t\t\t\t\t\t\t\t\t\t\t" + "|---------RPS-GAME---------|																								\r\n"+
										"\t\t\t\t\t\t\t\t\t\t\t" + "                           																									\r\n"+
										"\t\t\t\t\t\t\t\t\t\t\t" + "    Ultimate Winner is...   																								\r\n"+
										"\t\t\t\t\t\t\t\t\t\t\t" + "        "+greenbg+blacktext+bold+ winner +reset+greentext+blackbg+"       																								\r\n"+
										"\t\t\t\t\t\t\t\t\t\t\t" + "      Player 1: "+wp+"       																								\r\n"+
										"\t\t\t\t\t\t\t\t\t\t\t" + "      Player 2: "+wc+"       																								\r\n"+
										"\t\t\t\t\t\t\t\t\t\t\t" + "                           																									\r\n"+
										"\t\t\t\t\t\t\t\t\t\t\t" + "          {A}GAIN            																								\r\n"+
										"\t\t\t\t\t\t\t\t\t\t\t" + "           {E}XIT           																								\r\n"+
										"\t\t\t\t\t\t\t\t\t\t\t" + "    {TYPE ANY TO RETURN}    																								\r\n"+
										"\t\t\t\t\t\t\t\t\t\t\t" + "                           																									\r\n"+
										"\t\t\t\t\t\t\t\t\t\t\t" + "|--------------------------|																								");
								for(int q = 0 ; q <= 14 ; q++){
									System.out.print("																																																\r\n");
								}
								option = input.next().toUpperCase().charAt(0);
							}while(option == 'A');
						}
						
						//return
						else {
							continue;
						}
					}
					
					//return
					else {
						continue;
					}
					
				}
				
				//about
				else if (option == 'A') {
					
						System.out.print(greentext+blackbg);
						for(int q = 0 ; q <= 13 ; q++){
							System.out.print("																																																\r\n");
						}
						System.out.println(
								"\t\t\t\t\t\t\t\t\t\t\t" + "|---------RPS-GAME---------|																								\r\n"+
								"\t\t\t\t\t\t\t\t\t\t\t" + "                           																									\r\n"+
								"\t\t\t\t\t\t\t\t\t\t\t" + "                           																									\r\n"+
								"\t\t\t\t\t\t\t\t\t\t\t" + "  Created by Dwayne Derigay  																								\r\n"+
								"\t\t\t\t\t\t\t\t\t\t\t" + "      ICT1N2-SY.25-26       																								\r\n"+
								"\t\t\t\t\t\t\t\t\t\t\t" + "                           																									\r\n"+
								"\t\t\t\t\t\t\t\t\t\t\t" + "           RULES:            																								\r\n"+
								"\t\t\t\t\t\t\t\t\t\t\t" + "  1. Paper beats Rock       																								\r\n"+
								"\t\t\t\t\t\t\t\t\t\t\t" + "  2. Scissors beats Paper   																								\r\n"+
								"\t\t\t\t\t\t\t\t\t\t\t" + "  3. Rock beats Scissors    																								\r\n"+
								"\t\t\t\t\t\t\t\t\t\t\t" + "  4. Same Weapon is a Draw  																								\r\n"+
								"\t\t\t\t\t\t\t\t\t\t\t" + "                           																									\r\n"+
								"\t\t\t\t\t\t\t\t\t\t\t" + "    {TYPE ANY TO RETURN}    																								\r\n"+
								"\t\t\t\t\t\t\t\t\t\t\t" + "           {E}XIT           																								\r\n"+
								"\t\t\t\t\t\t\t\t\t\t\t" + "                           																									\r\n"+
								"\t\t\t\t\t\t\t\t\t\t\t" + "|--------------------------|																								");
						for(int q = 0 ; q <= 13 ; q++){
							System.out.print("																																																\r\n");
						}
						option = input.next().toUpperCase().charAt(0);
						if (option != 'E') {
							
						}
					}
			}while(option != 'E');
				for (int y = 1 ; y <= 40 ; y++) {
					System.out.println("\r\n");
					}
				
				System.out.print(greentext+blackbg);
				
					System.out.print(exit0);
		
				option = input.next().toUpperCase().charAt(0);
				
				if (option == 'Y'){
		
					for (int y = 1 ; y <= 40 ; y++) {
						System.out.println("\r\n");
						}
					
					System.out.print(exit1);
					for (int w = 1 ; w <= 21 ; w++) {
						System.out.print(" /");
						Thread.sleep(400);
					}
				
					System.out.println(exit2);
					System.out.println(exit3);
					Thread.sleep(2000);
		
					for (int y = 1 ; y <= 40 ; y++) {
						System.out.println("\r\n");
						}
					
					System.out.println(exit4);
					System.exit(0);
				}
		}while(true);
	}
	
	static String round = 
			"																																																\r\n"+
			"																																																\r\n"+
			"																																																\r\n"+
			"																																																\r\n"+
			"																																																\r\n"+
			"																																																\r\n"+
			"																																																\r\n"+
			"																																																\r\n"+
			"																																																\r\n"+
			"																																																\r\n"+
			"																																																\r\n"+
			"																																																\r\n"+
			"																																																\r\n"+
			"																																																\r\n"+
			"																																																\r\n"+
			"																																																\r\n"+
			"\t\t\t\t\t\t\t\t\t\t\t" + "|---------RPS-GAME---------|																								\r\n"+
			"\t\t\t\t\t\t\t\t\t\t\t" + "|                          |																								\r\n"+
			"\t\t\t\t\t\t\t\t\t\t\t" + "|                          |																								\r\n"+
			"\t\t\t\t\t\t\t\t\t\t\t" + "|                          |																								\r\n"+
			"\t\t\t\t\t\t\t\t\t\t\t" + "|        ENTER             |																								\r\n"+
			"\t\t\t\t\t\t\t\t\t\t\t" + "|        NUMBER            |																								\r\n"+
			"\t\t\t\t\t\t\t\t\t\t\t" + "|        OF ROUNDS         |																								\r\n"+
			"\t\t\t\t\t\t\t\t\t\t\t" + "|                          |																								\r\n"+
			"\t\t\t\t\t\t\t\t\t\t\t" + "|                          |																								\r\n"+
			"\t\t\t\t\t\t\t\t\t\t\t" + "|                          |																								\r\n"+
			"\t\t\t\t\t\t\t\t\t\t\t" + "|--------------------------|																								\r\n"+
			"																																																\r\n"+
			"																																																\r\n"+
			"																																																\r\n"+
			"																																																\r\n"+
			"																																																\r\n"+
			"																																																\r\n"+
			"																																																\r\n"+
			"																																																\r\n"+
			"																																																\r\n"+
			"																																																\r\n"+
			"																																																\r\n"+
			"																																																\r\n"+
			"																																																\r\n"+
			"																																																\r\n"+
			"																																																\r\n"+
			"																																																\r\n";
		
	static String start = 
			"																																																\r\n"+
			"																																																\r\n"+
			"																																																\r\n"+
			"																																																\r\n"+
			"																																																\r\n"+
			"																																																\r\n"+
			"																																																\r\n"+
			"																																																\r\n"+
			"																																																\r\n"+
			"																																																\r\n"+
			"																																																\r\n"+
			"																																																\r\n"+
			"																																																\r\n"+
			"																																																\r\n"+
			"																																																\r\n"+
			"																																																\r\n"+
			"																																																\r\n"+
			"																																																\r\n"+
			"																																																\r\n"+
			"\t\t\t\t\t\t\t\t\t" + "                -{TYPE ANY TO RETURN}-                																															\r\n"+
			"\t\t\t\t\t\t\t\t\t" + "|----------------------RPS-GAME----------------------|																																	\r\n"+
			"\t\t\t\t\t\t\t\t\t" + "|Loading...";
	
	static String start1 = 
			"\t\t\t\t\t\t\t\t\t" + "                      -{S}TART-                       																															\r\n"+
			"																																																\r\n"+
			"																																																\r\n"+
			"																																																\r\n"+
			"																																																\r\n"+
			"																																																\r\n"+
			"																																																\r\n"+
			"																																																\r\n"+
			"																																																\r\n"+
			"																																																\r\n"+
			"																																																\r\n"+
			"																																																\r\n"+
			"																																																\r\n"+
			"																																																\r\n"+
			"																																																\r\n"+
			"																																																\r\n"+
			"																																																\r\n"+
			"																																																\r\n"+
			"																																																\r\n"+
			"																																																\r\n";
	
	
	
	static String exit0 = 
			"																																																\r\n"+
			"																																																\r\n"+
			"																																																\r\n"+
			"																																																\r\n"+
			"																																																\r\n"+
			"																																																\r\n"+
			"																																																\r\n"+
			"																																																\r\n"+
			"																																																\r\n"+
			"																																																\r\n"+
			"																																																\r\n"+
			"																																																\r\n"+
			"																																																\r\n"+
			"																																																\r\n"+
			"																																																\r\n"+
			"																																																\r\n"+
			"																																																\r\n"+
			"																																																\r\n"+
			"																																																\r\n"+
			"\t\t\t\t\t\t\t\t\t" + "                       -{Y}ES-                      	 																																\r\n"+
			"\t\t\t\t\t\t\t\t\t" + "|---------------------RPS--GAME----------------------|																																	\r\n"+
			"\t\t\t\t\t\t\t\t\t" + "|                   ARE YOU SURE?                    |																																	\r\n"+
			"\t\t\t\t\t\t\t\t\t" + "|----------------------------------------------------|																																	\r\n"+
			"\t\t\t\t\t\t\t\t\t" + "                 {TYPE ANY TO RETURN}                 																																	\r\n"+
			"																																																\r\n"+
			"																																																\r\n"+
			"																																																\r\n"+
			"																																																\r\n"+
			"																																																\r\n"+
			"																																																\r\n"+
			"																																																\r\n"+
			"																																																\r\n"+
			"																																																\r\n"+
			"																																																\r\n"+
			"																																																\r\n"+
			"																																																\r\n"+
			"																																																\r\n"+
			"																																																\r\n"+
			"																																																\r\n"+
			"																																																\r\n"+
			"																																																\r\n"+
			"																																																\r\n"+
			"																																																\r\n";
	static String exit1 = "																																																\r\n"+
				"																																																\r\n"+
				"																																																\r\n"+
				"																																																\r\n"+
				"																																																\r\n"+
				"																																																\r\n"+
				"																																																\r\n"+
				"																																																\r\n"+
				"																																																\r\n"+
				"																																																\r\n"+
				"																																																\r\n"+
				"																																																\r\n"+
				"																																																\r\n"+
				"																																																\r\n"+
				"																																																\r\n"+
				"																																																\r\n"+
				"																																																\r\n"+
				"																																																\r\n"+
				"																																																\r\n"+
				"\t\t\t\t\t\t\t\t\t" + "                                                      																																	\r\n"+
				"\t\t\t\t\t\t\t\t\t" + "|----------------------RPS-GAME----------------------|																																	\r\n"+
				"\t\t\t\t\t\t\t\t\t" + "|Exiting...";
		/*for (int i = 1 ; i <= 22 ; i++) {
			System.out.print(" /");
			Thread.sleep(600);
		}*/
	static String exit2 = 
								   "|																																			";
	static String exit3 = 
				"\t\t\t\t\t\t\t\t\t" + "|----------------------------------------------------|																																	\r\n"+
				"\t\t\t\t\t\t\t\t\t" + "                                                      																																	\r\n"+
				"																																																\r\n"+
				"																																																\r\n"+
				"																																																\r\n"+
				"																																																\r\n"+
				"																																																\r\n"+
				"																																																\r\n"+
				"																																																\r\n"+
				"																																																\r\n"+
				"																																																\r\n"+
				"																																																\r\n"+
				"																																																\r\n"+
				"																																																\r\n"+
				"																																																\r\n"+
				"																																																\r\n"+
				"																																																\r\n"+
				"																																																\r\n"+
				"																																																\r\n"+
				"																																																\r\n"+
				"																																																\r\n";
		
	static String exit4 = "																																																\r\n"+
				"																																																\r\n"+
				"																																																\r\n"+
				"																																																\r\n"+
				"																																																\r\n"+
				"																																																\r\n"+
				"																																																\r\n"+
				"																																																\r\n"+
				"																																																\r\n"+
				"																																																\r\n"+
				"																																																\r\n"+
				"																																																\r\n"+
				"																																																\r\n"+
				"																																																\r\n"+
				"																																																\r\n"+
				"																																																\r\n"+
				"																																																\r\n"+
				"\t\t\t\t\t\t\t\t\t\t\t" + "|---------RPS-GAME---------|																								\r\n"+
				"\t\t\t\t\t\t\t\t\t\t\t" + "                           																									\r\n"+
				"\t\t\t\t\t\t\t\t\t\t\t" + "    Thank you for Playing!  																								\r\n"+
				"\t\t\t\t\t\t\t\t\t\t\t" + "       	   Goobye!          																								\r\n"+
				"\t\t\t\t\t\t\t\t\t\t\t" + "                           																									\r\n"+
				"\t\t\t\t\t\t\t\t\t\t\t" + "|--------------------------|																								\r\n"+
				"																																																\r\n"+
				"																																																\r\n"+
				"																																																\r\n"+
				"																																																\r\n"+
				"																																																\r\n"+
				"																																																\r\n"+
				"																																																\r\n"+
				"																																																\r\n"+
				"																																																\r\n"+
				"																																																\r\n"+
				"																																																\r\n"+
				"																																																\r\n"+
				"																																																\r\n"+
				"																																																\r\n"+
				"																																																\r\n"+
				"																																																\r\n"+
				"																																																\r\n";
}