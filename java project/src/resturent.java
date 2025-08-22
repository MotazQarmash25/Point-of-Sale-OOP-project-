import java.awt.*;
import java.awt.event.*;
import java.time.Month;
import java.util.*;
import javax.swing.*;

public class resturent extends  JFrame

{          private int order_count =1;
      private  JPanel main_panel1 ;
    private  JPanel view3 ;
    private  JPanel view2 ;
       private GregorianCalendar gc;

     private  String s11, s12;
    private   JLabel tmp2 , tmp1 ;
      private Icon image1;

    private double total =0.0;

    private  JPanel view2_left;

  private  JTextField counter1_text,counter2_text ,counter3_text ,counter4_text ,counter5_text ,counter6_text,
          counter7_text, counter8_text, counter9_text;


    private  int counter1 = 0, count1=20,counter2 = 0 , count2 =11,counter3 = 0, count3 =16,
    counter4= 0 , count4 =22,count5 =13 , counter5 = 0,counter6 = 0,count6 =17,  counter7=0,
        count7 =8 ,counter8 = 0,count8 =15, count9 =13 , counter9 ;

    private      JButton sub_total;
    private            JLabel  sub_total2 ;






    public  resturent()
      {
          super("An_Najah Rest ");
           setLayout(new BorderLayout());

          main_panel1 = new JPanel(new BorderLayout());           //viwe 1
          view2 = new JPanel(new BorderLayout());               //viwe 2
           view3 = new JPanel(new BorderLayout());               //viwe 3




          Icon delete = new ImageIcon(getClass().getResource("delete.jpeg"));







          JPanel  titel_panel = new JPanel(new BorderLayout());            // view 1 step 1  // rest name

            JLabel   najah = new JLabel("    An_Najah Rest");
          najah.setFont(new Font("Arial",Font.BOLD,25));
          najah.setForeground(Color.WHITE);

          titel_panel.add( najah,BorderLayout.WEST);



                                                                                    // view 1  order number

          JLabel   order = new JLabel("Orders #"+order_count+ "           " +
                  "                                                    ");
          order.setFont(new Font("Arial",Font.BOLD,18));
          order.setForeground(Color.WHITE);
          order.setBackground(Color.DARK_GRAY);
          titel_panel.add( order,BorderLayout.EAST);


          titel_panel.setPreferredSize(new Dimension(50,35));
          titel_panel.setBackground(Color.gray);
          main_panel1.add(titel_panel,BorderLayout.NORTH);






          gc =new GregorianCalendar();                                               // view 1 step 2  // date

          JPanel  date_panel =  new JPanel(new BorderLayout());


          JLabel   date= new JLabel(); date.setText("          "+gc.getTime().toString());

          date.setFont(new Font("Arial",Font.BOLD,12));
          date.setForeground(Color.WHITE);
          date_panel.add( date,BorderLayout.NORTH);

          date_panel.setPreferredSize(new Dimension(200,50));
          date_panel.setBackground(Color.gray);
          main_panel1.add(date_panel,BorderLayout.WEST);



                                                                            // view 1 step 4 // dieshes_panel

          JPanel dieshes_panel =new JPanel(new BorderLayout());
          dieshes_panel.setPreferredSize(new Dimension(200,200));
          dieshes_panel.setBackground(Color.RED);
          main_panel1.add(dieshes_panel,BorderLayout.CENTER);



          JPanel dieshes_titel = new JPanel(new BorderLayout());                    // dieshes_titel//   Settings Icon
          dieshes_titel.setPreferredSize(new Dimension(200,162));
          dieshes_titel.setBackground(Color.gray);
          dieshes_panel.add(dieshes_titel,BorderLayout.NORTH);



                                                                         //  dieshes_titel      DIVIDE TITLE TO 3 PATRS

          JPanel dieshes_titelup = new JPanel(new FlowLayout());                  // up
          dieshes_titelup.setPreferredSize(new Dimension(200,45));
          dieshes_titelup.setBackground(Color.gray);
          dieshes_titel .add(dieshes_titelup,BorderLayout.NORTH);



          JPanel dieshes_titelceneter = new JPanel(new FlowLayout(FlowLayout.LEFT));              //center
          dieshes_titelceneter.setPreferredSize(new Dimension(200,45));
          dieshes_titelceneter.setBackground(Color.GRAY);
          dieshes_titel .add(dieshes_titelceneter,BorderLayout.CENTER);


          JButton HOT_Dishes = new JButton("HOT Dishes");                      //HOT_Dishes
          HOT_Dishes.setBackground(Color.GRAY);
          HOT_Dishes.setForeground(Color.WHITE);
          dieshes_titelceneter.add(HOT_Dishes);


          JButton cold_Dishes = new JButton("Cold Dishes");                      //cold_Dishes
          cold_Dishes.setBackground(Color.GRAY);
          cold_Dishes.setForeground(Color.WHITE);
          dieshes_titelceneter.add(cold_Dishes);



          JButton soup = new JButton("SOUP");                      //soup
          soup.setBackground(Color.GRAY);
          soup.setForeground(Color.WHITE);
          dieshes_titelceneter.add(soup);


          JButton GRILL = new JButton("GRILL");                      //GRILL
          GRILL.setBackground(Color.GRAY);
          GRILL.setForeground(Color.WHITE);
          dieshes_titelceneter.add(GRILL);



          JButton Dessert= new JButton("Dessert");                      //Dessert
          Dessert.setBackground(Color.GRAY);
          Dessert.setForeground(Color.WHITE);
          dieshes_titelceneter.add(Dessert);



          JLabel empty = new JLabel("           " +                          // empty label
                  "                                   " +
                  "                     " +
                  "                                                         ") ;
          dieshes_titelceneter.add(empty);




                                                                                           // setting button

          Icon view33 = new ImageIcon(getClass().getResource("setting.jpeg"));
          JButton setting = new JButton(view33);
          setting.setBackground(Color.GRAY);

          dieshes_titelceneter.add(setting);

                                                                                            // setting action
          setting.addActionListener( new  ActionListener() {
                                         @Override
                                         public void actionPerformed (ActionEvent e) {
                                             if( e.getSource() == setting)
                                             {
                                                 main_panel1.setVisible(false);
                                                 view3.setBackground(Color.gray);
                                                 add(view3,BorderLayout.CENTER);
                                                 view3.setVisible(true);
                                             }
                                         }
                                     }

          );









          JPanel dieshes_titeldown = new JPanel(new BorderLayout());                    // DOWN
          dieshes_titeldown.setPreferredSize(new Dimension(200,45));
          dieshes_titeldown.setBackground(Color.GRAY);
          dieshes_titel .add(dieshes_titeldown,BorderLayout.SOUTH);





                                                                                           // chose dishes

          JLabel  chose_dishes   =new JLabel("          Choose Dishes")     ;
          chose_dishes.setFont(new Font("Arial",Font.BOLD,17));
          chose_dishes.setForeground(Color.WHITE);
          dieshes_titeldown.add( chose_dishes, BorderLayout.WEST);




                                                                                  // List of options // combobox
           String names[] = {"Dine in","To go"," Delivery"};
          JComboBox List_of_options   =new JComboBox(names)     ;

          List_of_options.setBackground(Color.LIGHT_GRAY);

          dieshes_titeldown.add( List_of_options , BorderLayout.EAST);









          JPanel  photes_panel = new JPanel(new FlowLayout(FlowLayout.LEFT));            //photo panel

          photes_panel .setPreferredSize(new Dimension(150,162));
          photes_panel .setBackground(Color.GRAY);
          dieshes_panel.add(photes_panel,BorderLayout.CENTER);





          JPanel photo_one =     new JPanel(new BorderLayout())   ;                                      //  photo_one
          photo_one .setPreferredSize(new Dimension(300,300));
          photo_one .setBackground(Color.darkGray);
          photes_panel.add(photo_one);


          Icon photo1 = new ImageIcon(getClass().getResource("photo_one.jpeg"));                 // Icon photo1
          JButton fist_photo = new JButton(photo1);
           fist_photo.setBackground(Color.darkGray);
          photo_one.add(fist_photo,BorderLayout.NORTH);


                                                                                                  // price photo one

          JLabel  name1 =      new JLabel("    Spicy seasoned seafood noodles  2.30$")   ;
          name1.setFont(new Font("Arial",Font.BOLD,14)) ;
           name1.setForeground(Color.WHITE);
          photo_one.add(name1,BorderLayout.CENTER);






          double price1 =2.30;
                                                                        // count photo one
          JLabel  amount1 =  new JLabel(   "                               "+ count1 +" Bowls avialable")   ;
          amount1.setFont(new Font("Arial",Font.BOLD,12)) ;
          amount1.setForeground(Color.WHITE);
          photo_one.add(amount1,BorderLayout.SOUTH);



                                                                                    // fist_photo action
          fist_photo.addActionListener( new  ActionListener() {
              @Override
              public void actionPerformed (ActionEvent e) {
                  if( e.getSource() == fist_photo)
                  {   if(count1 !=0)
                     {  count1--;
                      amount1.setText (   "                               "+ count1 +" Bowls avialable");

                                  counter1++;
                          counter1_text.setText (  ""+counter1);
                          total+=(double) price1;

                     }

                  }
              }
          }

          );






          JPanel photo_two =     new JPanel(new BorderLayout())   ;                                     //  photo_two
          photo_two .setPreferredSize(new Dimension(300,300));
          photo_two .setBackground(Color.darkGray);
          photes_panel.add(photo_two);


          Icon photo2 = new ImageIcon(getClass().getResource("photo_tow.jpeg"));                 // Icon photo2
          JButton second_photo = new JButton(photo2);
          second_photo.setBackground(Color.darkGray);
          photo_two.add(second_photo,BorderLayout.NORTH);


                                                                                                  // price photo tow

          JLabel  name2=      new JLabel("   Salted Pata with mushroom sause  2.70$")   ;
          name2.setFont(new Font("Arial",Font.BOLD,14)) ;
          name2.setForeground(Color.WHITE);
          photo_two.add(name2,BorderLayout.CENTER);

          double price2 =2.70;
                                                                     // count photo tow
          JLabel  amount2 =  new JLabel(   "                               "+ count2 +" Bowls avialable")   ;
          amount2.setFont(new Font("Arial",Font.BOLD,12)) ;
          amount2.setForeground(Color.WHITE);
          photo_two.add(amount2,BorderLayout.SOUTH);


                                                                               // second_photo action
          second_photo.addActionListener( new  ActionListener() {
              @Override
              public void actionPerformed (ActionEvent e) {
                  if( e.getSource() ==  second_photo)
                  {   if(count2 !=0)
                  {  count2--;
                      amount2.setText (   "                               "+ count2 +" Bowls avialable");

                      counter2++;
                       counter2_text.setText (  ""+counter2);
                       total+=price2;

                  }

                  }
              }
          }

          );






          JPanel photo_three =     new JPanel(new BorderLayout())   ;                             //  photo_three
          photo_three .setPreferredSize(new Dimension(300,300));
          photo_three .setBackground(Color.darkGray);
          photes_panel.add(photo_three);


          Icon photo3 = new ImageIcon(getClass().getResource("photo_three.jpeg "));               // Icon photo3
          JButton third_photo = new JButton(photo3);
          third_photo .setBackground(Color.darkGray);
          photo_three.add(third_photo ,BorderLayout.NORTH);


                                                                                                 // price photo three

          JLabel  name3=      new JLabel(" Beef dumpling in hot and sour soup  3$")   ;
          name3.setFont(new Font("Arial",Font.BOLD,14)) ;
          name3.setForeground(Color.WHITE);
          photo_three.add(name3,BorderLayout.CENTER);

          double price3 =3;
                                                                  // count photo three
          JLabel  amount3 =  new JLabel(   "                               "+ count3 +" Bowls avialable")   ;
          amount3.setFont(new Font("Arial",Font.BOLD,12)) ;
          amount3.setForeground(Color.WHITE);
          photo_three.add(amount3,BorderLayout.SOUTH);


                                                                             // third_photo action
          third_photo.addActionListener( new  ActionListener() {
              @Override
              public void actionPerformed (ActionEvent e) {
                  if( e.getSource() ==  third_photo)
                  {   if(count3 !=0)
                  {  count3--;
                      amount3.setText (   "                               "+ count3 +" Bowls avialable");

                      counter3++;
                       counter3_text.setText (  ""+counter3);
                       total+=price3;

                  }

                  }
              }
          }

          );










          JPanel photo_four =     new JPanel(new BorderLayout())   ;                            //  photo_four
          photo_four .setPreferredSize(new Dimension(300,300));
          photo_four .setBackground(Color.darkGray);
          photes_panel.add(photo_four);



          Icon photo4 = new ImageIcon(getClass().getResource("photo_four.jpeg "));             // Icon photo4
          JButton forth_photo = new JButton(photo4);
          forth_photo .setBackground(Color.darkGray);
          photo_four.add( forth_photo ,BorderLayout.NORTH);


                                                                                              // price photo four

          JLabel  name4=  new JLabel("    Healthy noodle with spinach leaf  3.3$")   ;
          name4.setFont(new Font("Arial",Font.BOLD,14)) ;
          name4.setForeground(Color.WHITE);
          photo_four.add(name4,BorderLayout.CENTER);

          double price4 =3.3;
                                                                          // count photo four

          JLabel  amount4 =  new JLabel(   "                               "+ count4 +" Bowls avialable")   ;
          amount4.setFont(new Font("Arial",Font.BOLD,12)) ;
          amount4.setForeground(Color.WHITE);
          photo_four.add(amount4,BorderLayout.SOUTH);



                                                                              //     photo four action
          forth_photo.addActionListener( new  ActionListener() {
              @Override
              public void actionPerformed (ActionEvent e) {
                  if( e.getSource() == forth_photo)
                  {   if(count4 !=0)
                  {  count4--;
                      amount4.setText (   "                               "+ count4 +" Bowls avialable");

                      counter4++;
                      counter4_text.setText (  ""+counter4);
                      total+=price4;

                  }

                  }
              }
          }

          );



















          JPanel photo_five =     new JPanel(new BorderLayout())   ;                            //  photo_five
          photo_five .setPreferredSize(new Dimension(300,300));
          photo_five .setBackground(Color.darkGray);
          photes_panel.add(photo_five);


          Icon photo5 = new ImageIcon(getClass().getResource("photo_five.jpeg "));             // Icon photo5
          JButton fifth_photo = new JButton(photo5);
          fifth_photo .setBackground(Color.darkGray);
          photo_five.add( fifth_photo ,BorderLayout.NORTH);


                                                                                               // price photo five

          JLabel  name5=  new JLabel("    Hot spicy fried rice with omelet  3.5$")   ;
          name5.setFont(new Font("Arial",Font.BOLD,14)) ;
          name5.setForeground(Color.WHITE);
          photo_five.add(name5,BorderLayout.CENTER);


          double price5 =3.5;                                                                    // count photo five

          JLabel  amount5 =  new JLabel(   "                               "+ count5 +" Bowls avialable")   ;
          amount5.setFont(new Font("Arial",Font.BOLD,12)) ;
          amount5.setForeground(Color.WHITE);
          photo_five.add(amount5,BorderLayout.SOUTH);


                                                                                     // photo five action
          fifth_photo.addActionListener( new  ActionListener() {
              @Override
              public void actionPerformed (ActionEvent e) {
                  if( e.getSource() ==  fifth_photo)
                  {   if(count5 !=0)
                  {  count5--;
                      amount5.setText (   "                               "+ count5 +" Bowls avialable");

                      counter5++;
                      counter5_text.setText ( ""+counter5);
                      total+= price5;

                  }

                  }
              }
          }

          );







          JPanel photo_six =     new JPanel(new BorderLayout())   ;                                //  photo_six
          photo_six .setPreferredSize(new Dimension(300,300));
          photo_six .setBackground(Color.darkGray);
          photes_panel.add(photo_six);


          Icon photo6 = new ImageIcon(getClass().getResource("photo_six.jpeg "));             // Icon photo6
          JButton sixth_photo = new JButton(photo6);
          sixth_photo .setBackground(Color.darkGray);
          photo_six .add( sixth_photo ,BorderLayout.NORTH);


                                                                                            // price photo six

          JLabel  name6=  new JLabel("Spicy instant noodle with special omelette  3.6$")   ;
          name6.setFont(new Font("Arial",Font.BOLD,13)) ;
          name6.setForeground(Color.WHITE);
          photo_six .add(name6,BorderLayout.CENTER);


          double price6 =3.6;                                                                  // count photo six

          JLabel  amount6 =  new JLabel(   "                               "+ count6 +" Bowls avialable")   ;
          amount6.setFont(new Font("Arial",Font.BOLD,12)) ;
          amount6.setForeground(Color.WHITE);
          photo_six .add(amount6,BorderLayout.SOUTH);


                                                                                    // photo six action
          sixth_photo.addActionListener( new  ActionListener() {
              @Override
              public void actionPerformed (ActionEvent e) {
                  if( e.getSource() ==   sixth_photo)
                  {   if(count6 !=0)
                  {  count6--;
                      amount6.setText (   "                               "+ count6 +" Bowls avialable");

                      counter6++;
                      counter6_text.setText (  ""+counter6);
                      total+=   price6;

                  }

                  }
              }
          }

          );




                                                                                                // Cold_Dishes_panel



          JPanel  Cold_Dishes_panel = new JPanel(new FlowLayout(FlowLayout.LEFT));

          Cold_Dishes_panel .setPreferredSize(new Dimension(150,162));
          Cold_Dishes_panel .setBackground(Color.LIGHT_GRAY);




          JPanel photo_seven =     new JPanel(new BorderLayout())   ;                                //  photo_seven
          photo_seven  .setPreferredSize(new Dimension(300,300));
          photo_seven.setBackground(Color.darkGray);
          Cold_Dishes_panel .add(photo_seven);


          Icon photo7 = new ImageIcon(getClass().getResource("photo_seven.jpeg "));             // Icon photo8
          JButton seventh_photo = new JButton(photo7);
          seventh_photo .setBackground(Color.DARK_GRAY);
          photo_seven .add( seventh_photo ,BorderLayout.NORTH);


                                                                                           // price photo seven

          JLabel  name7=  new JLabel("                              Ice cream  1.25$")   ;
          name7.setFont(new Font("Arial",Font.BOLD,13)) ;
          name7.setForeground(Color.WHITE);
          photo_seven .add(name7,BorderLayout.CENTER);


          double price7 =1.25;                                                               // count photo seven

          JLabel  amount7 =  new JLabel(   "                             "+ count7 +" Bowls avialable")   ;
          amount7.setFont(new Font("Arial",Font.BOLD,12)) ;
          amount7.setForeground(Color.WHITE);
          photo_seven .add(amount7,BorderLayout.SOUTH);


                                                                         //     photo seven action
          seventh_photo.addActionListener( new  ActionListener() {
              @Override
              public void actionPerformed (ActionEvent e) {
                  if( e.getSource() ==   seventh_photo)
                  {   if(count7 !=0)
                  {  count7--;
                      amount7.setText (   "                               "+ count7 +" Bowls avialable");

                      counter7++;
                      counter7_text.setText (  ""+counter7);
                      total+=price7;

                  }

                  }
              }
          }

          );





                                                                                   // Soup_panel



          JPanel  Soup_panel = new JPanel(new FlowLayout(FlowLayout.LEFT));

          Soup_panel .setPreferredSize(new Dimension(150,162));
          Soup_panel .setBackground(Color.LIGHT_GRAY);





          JPanel photo_eight =     new JPanel(new BorderLayout())   ;                                //  photo_eight
          photo_eight  .setPreferredSize(new Dimension(300,300));
          photo_eight.setBackground(Color.darkGray);
          Soup_panel .add(photo_eight);


          Icon photo8 = new ImageIcon(getClass().getResource("photo_eight.jpg "));             // Icon photo8
          JButton eighth_photo = new JButton(photo8);
          eighth_photo .setBackground(Color.DARK_GRAY);
          photo_eight .add( eighth_photo ,BorderLayout.NORTH);


                                                                                             // price photo eight

          JLabel  name8=  new JLabel("                                 Soup  1.75$")   ;
          name8.setFont(new Font("Arial",Font.BOLD,13)) ;
          name8.setForeground(Color.WHITE);
          photo_eight .add(name8,BorderLayout.CENTER);


          double price8 =1.75;                                                               // count photo eight

          JLabel  amount8 =  new JLabel(   "                             "+ count8 +" Bowls avialable")   ;
          amount8.setFont(new Font("Arial",Font.BOLD,12)) ;
          amount8.setForeground(Color.WHITE);
          photo_eight .add(amount8,BorderLayout.SOUTH);

                                                                                // photo eight action
          eighth_photo.addActionListener( new  ActionListener() {
              @Override
              public void actionPerformed (ActionEvent e) {
                  if( e.getSource() ==   eighth_photo)
                  {   if(count8 != 0)
                  {  count8--;
                      amount8.setText (   "                               "+ count8 +" Bowls avialable");

                      counter8++;
                      counter8_text.setText (  ""+counter8);
                      total+= price8;

                  }

                  }
              }
          }

          );





                                                                                           // Grill_panel



          JPanel  Grill_panel = new JPanel(new FlowLayout(FlowLayout.LEFT));

          Grill_panel .setPreferredSize(new Dimension(150,162));
          Grill_panel .setBackground(Color.LIGHT_GRAY);





          JPanel photo_nine =     new JPanel(new BorderLayout())   ;                                //  photo_nine
          photo_nine  .setPreferredSize(new Dimension(300,300));
          photo_nine .setBackground(Color.darkGray);
          Grill_panel.add(photo_nine);


          Icon photo9 = new ImageIcon(getClass().getResource("photo_nine.jpeg "));             // Icon photo9
          JButton ninth_photo = new JButton(photo9);
          ninth_photo .setBackground(Color.DARK_GRAY);
          photo_nine .add( ninth_photo ,BorderLayout.NORTH);


                                                                                          // price photo nine

          JLabel  name9=  new JLabel("                              Grill food  4.5$")   ;
          name9.setFont(new Font("Arial",Font.BOLD,13)) ;
          name9.setForeground(Color.WHITE);
          photo_nine .add(name9,BorderLayout.CENTER);


          double price9 =4.5;                                                               // count photo nine

          JLabel  amount9 =  new JLabel(   "                           "+ count9 +" Bowls avialable")   ;
          amount9.setFont(new Font("Arial",Font.BOLD,12)) ;
          amount9.setForeground(Color.WHITE);
          photo_nine .add(amount9,BorderLayout.SOUTH);


                                                                                   // photo nine action
          ninth_photo.addActionListener( new  ActionListener() {
              @Override
              public void actionPerformed (ActionEvent e) {
                  if( e.getSource() ==   ninth_photo)
                  {   if(count9 != 0)
                  {  count9--;
                      amount9.setText (   "                               "+ count9 +" Bowls avialable");

                      counter9++;
                      counter9_text.setText (  ""+counter9);
                      total+=  price9;


                  }

                  }
              }
          }

          );






                                                                                              // Grill action
          GRILL.addActionListener( new  ActionListener() {
                                       @Override
                                       public void actionPerformed (ActionEvent e) {
                                           if( e.getSource() == GRILL)
                                           {
                                               photes_panel.setVisible(false);
                                               Cold_Dishes_panel.setVisible(false);
                                               Soup_panel.setVisible(false);

                                               dieshes_panel.add(Grill_panel,BorderLayout.CENTER);
                                               Grill_panel.setVisible(true);
                                           }
                                       }
                                   }

          );

                                                                                            // Soup action
          soup.addActionListener( new  ActionListener() {
                                      @Override
                                      public void actionPerformed (ActionEvent e) {
                                          if( e.getSource() == soup)
                                          {   Cold_Dishes_panel.setVisible(false);
                                              photes_panel.setVisible(false);
                                              Grill_panel.setVisible(false);
                                              dieshes_panel.add(Soup_panel,BorderLayout.CENTER);
                                              Soup_panel.setVisible(true);
                                          }
                                      }
                                  }

          );

                                                                                         // cold dishes action
          cold_Dishes.addActionListener( new  ActionListener() {
                                      @Override
                                      public void actionPerformed (ActionEvent e) {
                                          if( e.getSource() == cold_Dishes)
                                          {    Soup_panel.setVisible(false);
                                              photes_panel.setVisible(false);
                                              Grill_panel.setVisible(false);
                                              dieshes_panel.add(Cold_Dishes_panel,BorderLayout.CENTER);
                                              Cold_Dishes_panel.setVisible(true);
                                          }
                                      }
                                  }

          );
                                                                                     // HOT_dishes action
          HOT_Dishes.addActionListener( new  ActionListener() {
                                       @Override
                                       public void actionPerformed (ActionEvent e) {
                                           if( e.getSource() == HOT_Dishes)
                                           {
                                               photes_panel.setVisible(true);
                                                Grill_panel.setVisible(false);
                                               Soup_panel.setVisible(false);
                                               Cold_Dishes_panel.setVisible(false);
                                           }
                                       }
                                   }

          );








          JPanel sub_view =new JPanel(new BorderLayout());                     // view 1 step 7
          sub_view.setPreferredSize(new Dimension(400,100));
          sub_view.setBackground(Color.DARK_GRAY);
          main_panel1.add(sub_view,BorderLayout.EAST);




                                                                                            // north_panel_sub
          JPanel north_panel_sub =new JPanel(new FlowLayout(FlowLayout.LEFT));
          north_panel_sub.setPreferredSize(new Dimension(100,60));
          north_panel_sub.setBackground(Color.DARK_GRAY);
          sub_view.add(north_panel_sub,BorderLayout.NORTH);



                                                                                      // Dine In Button
          JButton Dine_In = new JButton(" Dine In ");

          Dine_In.setForeground(Color.WHITE);
          Dine_In .setBackground(Color.DARK_GRAY);

          north_panel_sub.add( Dine_In);




                                                                                    // TO Go Button
          JButton TO_Go = new JButton(" TO Go ");

          TO_Go.setForeground(Color.WHITE);
          TO_Go .setBackground(Color.DARK_GRAY);

          north_panel_sub.add( TO_Go);



                                                                                    // Delivery Button
          JButton Delivery = new JButton(" Delivery ");

          Delivery.setForeground(Color.WHITE);
          Delivery .setBackground(Color.DARK_GRAY);

          north_panel_sub.add( Delivery);

                                                                                  // combobox Action
          List_of_options.addActionListener( new  ActionListener() {
              @Override
              public void actionPerformed (ActionEvent e) {
                  if( List_of_options.getSelectedIndex() == 0)
                  {
                      Dine_In.setBackground(Color.PINK);
                      Delivery .setBackground(Color.DARK_GRAY);
                      TO_Go .setBackground(Color.DARK_GRAY);


                  }
                  else if (List_of_options.getSelectedIndex() == 1)
                  {
                      Dine_In.setBackground(Color.DARK_GRAY);
                      Delivery .setBackground(Color.DARK_GRAY);
                      TO_Go .setBackground(Color.PINK);
                  }
                  else if (List_of_options.getSelectedIndex() ==2)
                  {
                      Dine_In.setBackground(Color.DARK_GRAY);
                      Delivery .setBackground(Color.PINK);
                      TO_Go .setBackground(Color.DARK_GRAY);

                  }
              }
          }

          );
                                                                                    // item
          JLabel item = new   JLabel("   Item  " +
                             "                                                                     " +
                               "           Qty         Price         ");


          item.setForeground(Color.WHITE);
          item .setBackground(Color.DARK_GRAY);

          north_panel_sub.add( item);










                                                                                 // sub_view_dishes
          JPanel sub_view_dishes =new JPanel(new FlowLayout(FlowLayout.LEFT));
          sub_view_dishes.setPreferredSize(new Dimension(100,100));
          sub_view_dishes.setBackground(Color.DARK_GRAY);
          sub_view.add(sub_view_dishes,BorderLayout.CENTER);





                                                                                                  //sub1
          Icon photo11 =new ImageIcon(getClass().getResource("photo1.jpeg"));
          JLabel  sub1 = new JLabel(photo11);
          sub_view_dishes.add(sub1);

          JLabel sub11 = new JLabel("  Spicy seasoned seafood noodles               ");

          sub11.setForeground(Color.WHITE);
              sub_view_dishes.add(sub11 );

               counter1_text =new JTextField(2);

          counter1_text.setText(""+counter1);
          counter1_text.setForeground(Color.WHITE);
          counter1_text.setBackground(Color.DARK_GRAY);
          counter1_text.setEditable(false);
          sub_view_dishes.add(counter1_text );


          JLabel price11 = new JLabel("       2.3$  ");
          price11.setForeground(Color.WHITE);

          sub_view_dishes.add(price11 );


          JTextField note1 =new JTextField(32);
          note1.setText("order note...");
          note1.setForeground(Color.WHITE);
          note1.setBackground(Color.DARK_GRAY);

          sub_view_dishes.add( note1 );

           JButton delete1=new JButton(delete);
          delete1.setBackground(Color.DARK_GRAY);
              sub_view_dishes.add( delete1 );


          delete1.addActionListener( new  ActionListener() {
              @Override
              public void actionPerformed (ActionEvent e) {
                  if( e.getSource() == delete1)

                  {    if(counter1 !=0)
                      total -= (price1*(double)counter1);




                      counter1 =0;
                      counter1_text.setText(""+counter1);


                  }
              }
          }

          );



                                                                                          //sub2
          Icon photo22 =new ImageIcon(getClass().getResource("photo2.jpeg"));
          JLabel  sub2 = new JLabel(photo22);
          sub_view_dishes.add(sub2);

          JLabel sub22 = new JLabel("  Salted Pata with mushroom sause                ");

          sub22.setForeground(Color.WHITE);
          sub_view_dishes.add(sub22 );

          counter2_text =new JTextField(2);

          counter2_text.setText(""+counter2);
          counter2_text.setForeground(Color.WHITE);
          counter2_text.setBackground(Color.DARK_GRAY);
          counter2_text.setEditable(false);
          sub_view_dishes.add(counter2_text );


          JLabel price22 = new JLabel("       2.7$  ");
          price22.setForeground(Color.WHITE);

          sub_view_dishes.add(price22 );


          JTextField note2 =new JTextField(32);
          note2.setText("order note...");
          note2.setForeground(Color.WHITE);
          note2.setBackground(Color.DARK_GRAY);

          sub_view_dishes.add( note2 );

          JButton delete2=new JButton(delete);
          delete2.setBackground(Color.DARK_GRAY);
          sub_view_dishes.add( delete2 );


          delete2.addActionListener( new  ActionListener() {
              @Override
              public void actionPerformed (ActionEvent e) {
                  if( e.getSource() == delete2)

                  {    if(counter2 !=0)
                      total -= (price2*counter2);
                      counter2 =0;
                      counter2_text.setText(""+counter2);

                  }
              }
          }

          );



                                                                                             //sub 3

          Icon photo33 =new ImageIcon(getClass().getResource("photo3.jpeg"));
          JLabel  sub3 = new JLabel(photo33);
          sub_view_dishes.add(sub3);

          JLabel sub33 = new JLabel("  Beef dumpling in hot and sour soup             ");

          sub33.setForeground(Color.WHITE);
          sub_view_dishes.add(sub33 );

          counter3_text =new JTextField(2);

          counter3_text.setText(""+counter3);
          counter3_text.setForeground(Color.WHITE);
          counter3_text.setBackground(Color.DARK_GRAY);
          counter3_text.setEditable(false);
          sub_view_dishes.add(counter3_text );


          JLabel price33 = new JLabel("       3$  ");
          price33.setForeground(Color.WHITE);

          sub_view_dishes.add(price33 );


          JTextField note3 =new JTextField(32);
          note3.setText("order note...");
          note3.setForeground(Color.WHITE);
          note3.setBackground(Color.DARK_GRAY);

          sub_view_dishes.add( note3 );

          JButton delete3=new JButton(delete);
          delete3.setBackground(Color.DARK_GRAY);
          sub_view_dishes.add( delete3 );


          delete3.addActionListener( new  ActionListener() {
                                         @Override
                                         public void actionPerformed (ActionEvent e) {
                                             if( e.getSource() == delete3)

                                             {    if(counter3 !=0)
                                                 total -= (price3*counter3);
                                                 counter3 =0;
                                                 counter3_text.setText(""+counter3);

                                             }
                                         }
                                     }

          );


                                                                                                   //sub4

          Icon photo44 =new ImageIcon(getClass().getResource("photo4.jpeg"));
          JLabel  sub4= new JLabel(photo44);
          sub_view_dishes.add(sub4);

          JLabel sub44 = new JLabel("  Healthy noodle with spinach leaf                  ");

          sub44.setForeground(Color.WHITE);
          sub_view_dishes.add(sub44 );

          counter4_text =new JTextField(2);

          counter4_text.setText(""+counter4);
          counter4_text.setForeground(Color.WHITE);
          counter4_text.setBackground(Color.DARK_GRAY);
          counter4_text.setEditable(false);
          sub_view_dishes.add(counter4_text );


          JLabel price44 = new JLabel("       3.3$  ");
          price44.setForeground(Color.WHITE);

          sub_view_dishes.add(price44 );


          JTextField note44 =new JTextField(32);
          note44.setText("order note...");
          note44.setForeground(Color.WHITE);
          note44.setBackground(Color.DARK_GRAY);

          sub_view_dishes.add( note44 );

          JButton delete4=new JButton(delete);
          delete4.setBackground(Color.DARK_GRAY);
          sub_view_dishes.add( delete4 );


          delete4.addActionListener( new  ActionListener() {
                                         @Override
                                         public void actionPerformed (ActionEvent e) {
                                             if( e.getSource() == delete4)

                                             {    if(counter4 !=0)
                                                 total -= (price4*counter4);
                                                 counter4 =0;
                                                 counter4_text.setText(""+counter4);

                                             }
                                         }
                                     }

          );




                                                                                        //sub5

          Icon photo55 =new ImageIcon(getClass().getResource("photo5.jpeg"));
          JLabel  sub5 = new JLabel(photo55);
          sub_view_dishes.add(sub5);

          JLabel sub55 = new JLabel("  Hot spicy fried rice with omelet                    ");

          sub55.setForeground(Color.WHITE);
          sub_view_dishes.add(sub55 );

          counter5_text =new JTextField(2);

          counter5_text.setText(""+counter5);
          counter5_text.setForeground(Color.WHITE);
          counter5_text.setBackground(Color.DARK_GRAY);
          counter5_text.setEditable(false);
          sub_view_dishes.add(counter5_text );


          JLabel price55 = new JLabel("       3.5$  ");
          price55.setForeground(Color.WHITE);

          sub_view_dishes.add(price55 );


          JTextField note5 =new JTextField(32);
          note5.setText("order note...");
          note5.setForeground(Color.WHITE);
          note5.setBackground(Color.DARK_GRAY);

          sub_view_dishes.add( note5 );

          JButton delete5=new JButton(delete);
          delete5.setBackground(Color.DARK_GRAY);
          sub_view_dishes.add( delete5 );


          delete5.addActionListener( new  ActionListener() {
                                         @Override
                                         public void actionPerformed (ActionEvent e) {
                                             if( e.getSource() == delete5)

                                             {    if(counter5 !=0)
                                                 total -= (price5*counter5);
                                                 counter5 =0;
                                                 counter5_text.setText(""+counter5);

                                             }
                                         }
                                     }

          );




                                                                                              //sub6

          Icon photo66 =new ImageIcon(getClass().getResource("photo6.jpeg"));
          JLabel  sub6 = new JLabel(photo66);
          sub_view_dishes.add(sub6);

          JLabel sub66 = new JLabel("  Spicy instant noodle with special omelette ");

          sub66.setForeground(Color.WHITE);
          sub_view_dishes.add(sub66 );

          counter6_text =new JTextField(2);

          counter6_text.setText(""+counter6);
          counter6_text.setForeground(Color.WHITE);
          counter6_text.setBackground(Color.DARK_GRAY);
          counter6_text.setEditable(false);
          sub_view_dishes.add(counter6_text );


          JLabel price66 = new JLabel("       3.6$  ");
          price66.setForeground(Color.WHITE);

          sub_view_dishes.add(price66 );


          JTextField note6 =new JTextField(32);
          note6.setText("order note...");
          note6.setForeground(Color.WHITE);
          note6.setBackground(Color.DARK_GRAY);

          sub_view_dishes.add( note6 );

          JButton delete6=new JButton(delete);
          delete6.setBackground(Color.DARK_GRAY);
          sub_view_dishes.add( delete6 );


          delete6.addActionListener( new  ActionListener() {
                                         @Override
                                         public void actionPerformed (ActionEvent e) {
                                             if( e.getSource() == delete6)

                                             {    if(counter6 !=0)
                                                 total -= (price6*counter6);
                                                 counter6 =0;
                                                 counter6_text.setText(""+counter6);

                                             }
                                         }
                                     }

          );




                                                                                         //sub7

          Icon photo77 =new ImageIcon(getClass().getResource("photo7.jpeg"));
          JLabel  sub7 = new JLabel(photo77);
          sub_view_dishes.add(sub7);

          JLabel sub77= new JLabel(" Ice cream                                " +
                                          "                          ");

          sub77.setForeground(Color.WHITE);
          sub_view_dishes.add(sub77 );

          counter7_text =new JTextField(2);

          counter7_text.setText(""+counter8);
          counter7_text.setForeground(Color.WHITE);
          counter7_text.setBackground(Color.DARK_GRAY);
          counter7_text.setEditable(false);
          sub_view_dishes.add(counter7_text );


          JLabel price77 = new JLabel("     1.25$  ");
          price77.setForeground(Color.WHITE);

          sub_view_dishes.add(price77 );


          JTextField note7 =new JTextField(32);
          note7.setText("order note...");
          note7.setForeground(Color.WHITE);
          note7.setBackground(Color.DARK_GRAY);

          sub_view_dishes.add( note7 );

          JButton delete7=new JButton(delete);
          delete7.setBackground(Color.DARK_GRAY);
          sub_view_dishes.add( delete7 );


          delete7.addActionListener( new  ActionListener() {
                                         @Override
                                         public void actionPerformed (ActionEvent e) {
                                             if( e.getSource() == delete2)

                                             {    if(counter7 !=0)
                                                 total -= (price7*counter7);
                                                 counter7 =0;
                                                 counter7_text.setText(""+counter7);

                                             }
                                         }
                                     }

          );



                                                                                             //sub8

          Icon photo88 =new ImageIcon(getClass().getResource("photo8.jpg"));
          JLabel  sub8 = new JLabel(photo88);
          sub_view_dishes.add(sub8);

          JLabel sub88 = new JLabel(" Soup                                                  " +
                                         "                     ");

          sub88.setForeground(Color.WHITE);
          sub_view_dishes.add(sub88 );

          counter8_text =new JTextField(2);

          counter8_text.setText(""+counter8);
          counter8_text.setForeground(Color.WHITE);
          counter8_text.setBackground(Color.DARK_GRAY);
          counter8_text.setEditable(false);
          sub_view_dishes.add(counter8_text );


          JLabel price88 = new JLabel("      1.75$  ");
          price88.setForeground(Color.WHITE);

          sub_view_dishes.add(price88 );


          JTextField note8 =new JTextField(32);
          note8.setText("order note...");
          note8.setForeground(Color.WHITE);
          note8.setBackground(Color.DARK_GRAY);

          sub_view_dishes.add( note8 );

          JButton delete8=new JButton(delete);
          delete8.setBackground(Color.DARK_GRAY);
          sub_view_dishes.add( delete8 );


          delete8.addActionListener( new  ActionListener() {
                                         @Override
                                         public void actionPerformed (ActionEvent e) {
                                             if( e.getSource() == delete8)

                                             {    if(counter8 !=0)
                                                 total -= (price8*counter8);
                                                 counter8 =0;
                                                 counter8_text.setText(""+counter8);

                                             }
                                         }
                                     }

          );


                                                                                                  //sub9

          Icon photo99 =new ImageIcon(getClass().getResource("photo9.jpeg"));
          JLabel  sub9 = new JLabel(photo99);
          sub_view_dishes.add(sub9);

          JLabel sub99 = new JLabel("    Grill food                                     " +
                                          "                 ");

          sub99.setForeground(Color.WHITE);
          sub_view_dishes.add(sub99 );

          counter9_text =new JTextField(2);

          counter9_text.setText(""+counter9);
          counter9_text.setForeground(Color.WHITE);
          counter9_text.setBackground(Color.DARK_GRAY);
          counter9_text.setEditable(false);
          sub_view_dishes.add(counter9_text );


          JLabel price99 = new JLabel("       4.5$  ");
          price99.setForeground(Color.WHITE);

          sub_view_dishes.add(price99 );


          JTextField note9 =new JTextField(32);
          note9.setText("order note...");
          note9.setForeground(Color.WHITE);
          note9.setBackground(Color.DARK_GRAY);

          sub_view_dishes.add( note9 );

          JButton delete9=new JButton(delete);
          delete9.setBackground(Color.DARK_GRAY);
          sub_view_dishes.add( delete9 );


          delete9.addActionListener( new  ActionListener() {
                                         @Override
                                         public void actionPerformed (ActionEvent e) {
                                             if( e.getSource() == delete9)

                                             {    if(counter9 !=0)
                                                 total -= (price9*counter9);
                                                 counter9 =0;
                                                 counter9_text.setText(""+counter9);

                                             }
                                         }
                                     }

          );









                                                                                         // paymant panel
          JPanel paymant =new JPanel(new  BorderLayout());
          paymant.setPreferredSize(new Dimension(80,100));
          paymant.setBackground(Color.DARK_GRAY);
          sub_view.add(paymant,BorderLayout.SOUTH);



                                                                               // SUB TOTAL
             sub_total = new JButton("Sub Total                                           " +
                                               "              $" +total);

          sub_total.setFont(new Font("Arial",Font.BOLD,14)) ;
          sub_total.setForeground(Color.WHITE);
          sub_total.setBackground(Color.darkGray);
          sub_total.setPreferredSize(new Dimension(80,40));
          paymant.add(sub_total,BorderLayout.NORTH);


                                                                                 // Sub Total action
          sub_total.addActionListener( new  ActionListener() {
              @Override
              public void actionPerformed (ActionEvent e) {
                  if( e.getSource() == sub_total)
                  {

                   total=counter1*price1+
                           counter2*price2+
                           counter3*price3+
                           counter4*price4+
                           counter5*price5+
                           counter6*price6+
                           counter7*price7+
                           counter8*price8+
                           counter9*price9;
                           sub_total.setText("Sub Total                                           " +
                              "             $" +total);
                      sub_total2.setText("Sub Total                                           " +
                              "       $" +total);
                  }
              }
          }

          );



                                                                                         //contiue_to_paymant

          JButton contiue_to_paymant = new JButton("             Contiue to Payment          ");
          contiue_to_paymant.setFont(new Font("Arial",Font.BOLD,18)) ;
          contiue_to_paymant.setForeground(Color.WHITE);
          contiue_to_paymant.setBackground(Color.pink);

          paymant.add( contiue_to_paymant,BorderLayout.CENTER);




                                                                          // contiue_to_paymant Action
          contiue_to_paymant.addActionListener( new  ActionListener() {
                                         @Override
                                         public void actionPerformed (ActionEvent e) {
                                             if( e.getSource() == contiue_to_paymant)
                                             {
                                                 main_panel1.setVisible(false);
                                                 view2.setBackground(Color.DARK_GRAY);
                                                 add(view2,BorderLayout.CENTER);
                                                 view2.setVisible(true);
                                                 sub_view_dishes.setBackground(Color.black);
                                                 view2_left.add(sub_view_dishes ,BorderLayout.CENTER);

                                             }
                                         }
                                     }

          );






          main_panel1.setBackground(Color.gray);

          add ( main_panel1, BorderLayout.CENTER);
        setResizable(false);















                          //////////////////////////// //////////////////////////////////    // view2







          JPanel view2_right =new JPanel(new BorderLayout());                // view2_right
          view2_right.setBackground(Color.GRAY);
          view2_right.setPreferredSize(new Dimension(600,90));
          view2.add(view2_right,BorderLayout.EAST);




          JPanel view2_center =new JPanel(new BorderLayout());                // view2_center
          view2_center.setBackground(Color.DARK_GRAY);
          view2_center.setPreferredSize(new Dimension(750,90));
          view2.add(view2_center,BorderLayout.CENTER);


          JLabel  Payment = new JLabel("   Payment ");                         //Payment titel
          Payment.setFont(new Font("Arial",Font.BOLD,25)) ;
          Payment.setPreferredSize(new Dimension(80,90));
          Payment.setForeground(Color.WHITE);
          Payment.setBackground(Color.BLACK);
          view2_center.add(Payment,BorderLayout.NORTH);




                                                                            // view2_center_center_panel
          JPanel view2_center_center_panel =new JPanel(new BorderLayout());
          view2_center_center_panel .setBackground(Color.darkGray);
          view2_center_center_panel .setPreferredSize(new Dimension(165,80));
          view2_center.add(view2_center_center_panel ,BorderLayout.CENTER);



                                                                                    // payment method panel
          JPanel payment_method_panel =new JPanel(new FlowLayout(FlowLayout.LEFT));

          payment_method_panel .setBackground(Color.DARK_GRAY);
          payment_method_panel .setPreferredSize(new Dimension(165,155));
          view2_center_center_panel.add(payment_method_panel ,BorderLayout.NORTH);



                                                                                      // Payment Method titel
          JLabel payment_method = new JLabel("   Payment Method");


          payment_method .setFont(new Font("Arial",Font.BOLD,23)) ;
          payment_method .setForeground(Color.WHITE);
          payment_method .setPreferredSize(new Dimension(500,35));
          payment_method_panel.add(payment_method );


                                                                                               // Credit_Card_button
          Icon Credit_Card_Photo = new ImageIcon(getClass().getResource("Credit_Card.jpeg "));

          JButton Credit_Card_button = new JButton(Credit_Card_Photo );
          Credit_Card_button .setBackground(Color.DARK_GRAY);
          payment_method_panel .add( Credit_Card_button ,BorderLayout.NORTH);



                                                                                             // Cash_button
          Icon Cash_button_photo= new ImageIcon(getClass().getResource("Cash_photo.jpeg "));

          JButton Cash_button = new JButton(Cash_button_photo );
          Cash_button .setBackground(Color.DARK_GRAY);
          payment_method_panel .add( Cash_button ,BorderLayout.NORTH);



                                                                               // Credit_Card_panel
          JPanel Credit_Card_panel =new JPanel(new FlowLayout(FlowLayout.LEFT));

          Credit_Card_panel .setBackground(Color.DARK_GRAY);
          Credit_Card_panel .setPreferredSize(new Dimension(165,155));
          view2_center_center_panel.add(Credit_Card_panel ,BorderLayout.CENTER);


                                                                                  // Cardholder Name
          JLabel  Cardholder_Name = new JLabel("   Cardholder Name");

          Cardholder_Name .setFont(new Font("Arial",Font.BOLD,17)) ;
          Cardholder_Name .setForeground(Color.WHITE);
          Cardholder_Name .setPreferredSize(new Dimension(500,35));
          Credit_Card_panel.add(Cardholder_Name );

                                                                                          //Cardholder text
         JTextField Cardholder_text = new JTextField();
          Cardholder_text  .setPreferredSize(new Dimension(520,35));
          Cardholder_text   .setForeground(Color.WHITE);
          Cardholder_text  .setBackground(Color.DARK_GRAY);
          Credit_Card_panel.add(Cardholder_text );


                                                                                   // Card Number

          JLabel Card_Number = new JLabel("   Card Number");

          Card_Number .setFont(new Font("Arial",Font.BOLD,17)) ;
          Card_Number .setForeground(Color.WHITE);
          Card_Number .setPreferredSize(new Dimension(500,35));
          Credit_Card_panel.add(Card_Number );

                                                                                         // Card Number text
          JTextField Card_Number_text = new JTextField();
          Card_Number_text  .setPreferredSize(new Dimension(520,35));
          Card_Number_text  .setForeground(Color.WHITE);
          Card_Number_text  .setBackground(Color.DARK_GRAY);
          Credit_Card_panel.add(Card_Number_text );


                                                                                   // Expiration Date

          JLabel  Expiration_Date = new JLabel("   Expiration Date");

          Expiration_Date .setFont(new Font("Arial",Font.BOLD,17)) ;
          Expiration_Date .setForeground(Color.WHITE);
          Expiration_Date .setPreferredSize(new Dimension(200,35));
          Credit_Card_panel.add(Expiration_Date );




                                                                                   //CVV
          JLabel  CVV = new JLabel("   CVV");

          CVV .setFont(new Font("Arial",Font.BOLD,17)) ;
          CVV .setForeground(Color.WHITE);
          CVV .setPreferredSize(new Dimension(250,35));
          Credit_Card_panel.add(CVV );




                                                                                     //Expiration Date text
          JTextField Expiration_Date_text = new JTextField();
          Expiration_Date_text  .setPreferredSize(new Dimension(200,35));
          Expiration_Date_text  .setForeground(Color.WHITE);
          Expiration_Date_text   .setBackground(Color.DARK_GRAY);
          Credit_Card_panel.add( Expiration_Date_text  );



                                                                           //CVV text
          JPasswordField CVV_text = new JPasswordField();
          CVV_text  .setPreferredSize(new Dimension(200,35));
          CVV_text  .setForeground(Color.WHITE);
          CVV_text  .setBackground(Color.DARK_GRAY);
          Credit_Card_panel.add( CVV_text  );



                                                                         //Credit_Card_button  Action
          Credit_Card_button.addActionListener( new  ActionListener() {
                                              @Override
                                              public void actionPerformed (ActionEvent e) {
                                                  if( e.getSource() == Credit_Card_button)
                                                  {
                                                      Credit_Card_panel.setVisible(true);
                                                  }
                                              }
                                          }

          );

                                                                                  //Cash_button
          Cash_button.addActionListener( new  ActionListener() {
                                                    @Override
                                                    public void actionPerformed (ActionEvent e) {
                                                        if( e.getSource() == Cash_button)
                                                        {
                                                            Credit_Card_panel.setVisible(false);


                                                        }
                                                    }
                                                }

          );



                                                                                             // payment confirm panel
                JPanel payment_confirm_panel =new JPanel(new FlowLayout(FlowLayout.LEFT));
          payment_confirm_panel.setBackground(Color.DARK_GRAY);
          payment_confirm_panel.setPreferredSize(new Dimension(165,80));
          view2_center.add(payment_confirm_panel,BorderLayout.SOUTH);

                                                                                         // canel button

          JButton canel_button = new JButton("           Canel          ");
          canel_button.setFont(new Font("Arial",Font.BOLD,18)) ;
          canel_button.setPreferredSize(new Dimension(250,40));
          canel_button.setForeground(Color.WHITE);
          canel_button.setBackground(Color.pink);

          payment_confirm_panel.add( canel_button);



                                                                                // canel button Action
          canel_button.addActionListener( new  ActionListener() {
                                                    @Override
                                                    public void actionPerformed (ActionEvent e) {
                                                        if( e.getSource() == canel_button)
                                                        {
                                                            main_panel1.setVisible(true);
                                                            view2.setVisible(false);
                                                            sub_view_dishes.setBackground(Color.DARK_GRAY);
                                                               sub_view.add(sub_view_dishes,BorderLayout.CENTER);
                                                        }
                                                    }
                                                }

          );




                                                                                    // payment confirm button

          JButton payment_confirm_button = new JButton("      Confirm Payment     ");
          payment_confirm_button.setFont(new Font("Arial",Font.BOLD,18)) ;
          payment_confirm_button.setPreferredSize(new Dimension(250,40));
          payment_confirm_button.setForeground(Color.WHITE);
          payment_confirm_button.setBackground(Color.pink);

          payment_confirm_panel.add(payment_confirm_button);



                                                                                    // payment confirm Action
          payment_confirm_button.addActionListener( new  ActionListener() {
              @Override
              public void actionPerformed (ActionEvent e) {
                  if( e.getSource() == payment_confirm_button)
                  {

                      order_count++;
                      order.setText("Orders #"+order_count+ "           " +
                              "                                                    ");

                        JOptionPane.showMessageDialog(null," Confirm Payment Successfully\n " +
                                " your bill  "+total);
                        total =0.0;
                       counter1 =0;  counter1_text.setText(""+counter1);
                       counter2=0 ;  counter2_text.setText(""+counter2);
                       counter3=0;   counter3_text.setText(""+counter3);
                       counter4=0;  counter4_text.setText(""+counter4);
                       counter5=0;  counter5_text.setText(""+counter5);
                       counter6=0;  counter6_text.setText(""+counter6);
                       counter7=0;  counter7_text.setText(""+counter7);
                      counter8=0;  counter8_text.setText(""+counter8);
                       counter9=0;  counter9_text.setText(""+counter9);
                      sub_total.setText("Sub Total                                           " +
                              "             $" +total);
                      sub_total2 = new JLabel("Sub Total                                           " +
                              "       $" +total);
                  }
              }
          }

          );








           view2_left =new JPanel(new BorderLayout());                // view2_left
          view2_left.setBackground(Color.BLACK);
          view2_left.setPreferredSize(new Dimension(400,90));
          view2.add( view2_left,BorderLayout.WEST);


            JLabel   confirmation = new JLabel("   Confirmation");                         //confirmation
          confirmation.setFont(new Font("Arial",Font.BOLD,25)) ;
          confirmation.setPreferredSize(new Dimension(80,90));
          confirmation.setForeground(Color.WHITE);
          confirmation.setBackground(Color.BLACK);
          view2_left .add(confirmation,BorderLayout.NORTH);



                                                                                // SUB TOTAL2
           sub_total2 = new JLabel("Sub Total                                           " +
                  "       $" +total);

          sub_total2.setFont(new Font("Arial",Font.BOLD,18)) ;
          sub_total2.setForeground(Color.WHITE);
          sub_total2.setBackground(Color.gray);
          sub_total2.setPreferredSize(new Dimension(80,40));
          view2_left.add(sub_total2,BorderLayout.SOUTH);







          ////////////////////////////////////////////////////////////// // view 3



             JPanel view3_titel =new JPanel(new FlowLayout(FlowLayout.LEFT));                // view3_titel panel
             view3_titel.setBackground(Color.darkGray);
             view3_titel.setPreferredSize(new Dimension(130,90));
              view3.add(view3_titel,BorderLayout.NORTH);


                                                                                              //Product_mangment

              JLabel  Product_mangment  =new JLabel("      Products managment ");

              Product_mangment.setFont(new Font("Arial",Font.BOLD,26));
               Product_mangment.setForeground(Color.WHITE);
               view3_titel.add((Product_mangment));




            JPanel dishies_panel1 =new JPanel(new BorderLayout());                // dishies_panel1
            dishies_panel1.setBackground(Color.RED);
              view3.add(dishies_panel1,BorderLayout.CENTER);




            JPanel setting1 =  new JPanel(new FlowLayout(FlowLayout.LEFT));                //   setting 1 panel
           setting1.setBackground(Color.darkGray);
           setting1.setPreferredSize(new Dimension(130,50));
            dishies_panel1.add(setting1,BorderLayout.NORTH);



          JButton hot_dieshes1  = new JButton(" HOT  Dishes");                          // hot_dieshes1
          hot_dieshes1.setForeground(Color.red);
          hot_dieshes1.setBackground(Color.DARK_GRAY);
          setting1 .add((hot_dieshes1 ));


                                                                                          // all sitting
          JLabel all_sitting  =new JLabel("  Cold   Dishes   SOUP   GRIL   Dessert   ");


          all_sitting.setForeground(Color.WHITE);
          setting1.add((all_sitting));





          JPanel Add_desh =  new JPanel(new FlowLayout(FlowLayout.LEFT));                //   Add_desh
          Add_desh.setBackground(Color.darkGray);
          dishies_panel1.add(Add_desh,BorderLayout.CENTER);



          JPanel photo_add =     new JPanel(new BorderLayout())   ;                          //  photo_add
          photo_add .setPreferredSize(new Dimension(300,300));
          photo_add .setBackground(Color.darkGray);
          Add_desh .add(photo_add);


          Icon photo_add1 = new ImageIcon(getClass().getResource("add_photo.jpeg"));          // Icon photo_add

          JButton photo_add11 = new JButton(photo_add1);                                        //photo_add button
          photo_add11.setBackground(Color.darkGray);
          photo_add .add(photo_add11,BorderLayout.CENTER);






          JPanel photo_one1 =     new JPanel(new BorderLayout())   ;                                 //  photo_one1
          photo_one1 .setPreferredSize(new Dimension(300,300));
          photo_one1 .setBackground(Color.darkGray);
          Add_desh.add(photo_one1);



          JLabel fist_photo1 = new JLabel(photo1);
          fist_photo1.setBackground(Color.darkGray);
          photo_one1.add(fist_photo1,BorderLayout.NORTH);

          JLabel name11 =new JLabel(name1.getText());
          name11.setFont(new Font("Arial",Font.BOLD,14)) ;
          name11.setForeground(Color.WHITE);
          photo_one1.add(name11,BorderLayout.CENTER);


          JButton edit1 = new JButton(" Edit dish");
          edit1.setForeground(Color.black);
          edit1.setBackground(Color.pink);
          edit1 .setFont(new Font("Arial",Font.BOLD,14));
          photo_one1.add( edit1 ,BorderLayout.SOUTH);




          JPanel photo_one2 =     new JPanel(new BorderLayout())   ;                                 //  photo_one2
          photo_one2 .setPreferredSize(new Dimension(300,300));
          photo_one2 .setBackground(Color.darkGray);
          Add_desh.add(photo_one2);



          JLabel fist_photo2 = new JLabel(photo2);
          fist_photo2.setBackground(Color.darkGray);
          photo_one2.add(fist_photo2,BorderLayout.NORTH);

          JLabel name22 =new JLabel(name2.getText());
          name22.setFont(new Font("Arial",Font.BOLD,14)) ;
          name22.setForeground(Color.WHITE);
          photo_one2.add(name22,BorderLayout.CENTER);


          JButton edit2 = new JButton(" Edit dish");
          edit2.setForeground(Color.black);
          edit2.setBackground(Color.pink);
          edit2 .setFont(new Font("Arial",Font.BOLD,14));

          photo_one2.add( edit2 ,BorderLayout.SOUTH);



          JPanel photo_one3 =     new JPanel(new BorderLayout())   ;                                 //  photo_one3
          photo_one3 .setPreferredSize(new Dimension(300,300));
          photo_one3 .setBackground(Color.darkGray);
          Add_desh.add(photo_one3);



          JLabel fist_photo3 = new JLabel(photo3);
          fist_photo3.setBackground(Color.darkGray);
          photo_one3.add(fist_photo3,BorderLayout.NORTH);

          JLabel name33 =new JLabel(name3.getText());
          name33.setFont(new Font("Arial",Font.BOLD,14)) ;
          name33.setForeground(Color.WHITE);
          photo_one3.add(name33,BorderLayout.CENTER);


          JButton edit3 = new JButton(" Edit dish");
          edit3.setForeground(Color.black);
          edit3.setBackground(Color.pink);
          edit3 .setFont(new Font("Arial",Font.BOLD,14));

          photo_one3.add( edit3 ,BorderLayout.SOUTH);




          JPanel image =     new JPanel(new BorderLayout())   ;                             //  panel add image
          image .setPreferredSize(new Dimension(300,300));
          image.setBackground(Color.darkGray);
          tmp2 = new JLabel(" ");
          image.add(tmp2 ,BorderLayout.SOUTH);
          tmp1 = new JLabel("");
          image.add(tmp1 ,BorderLayout.EAST);
          Add_desh.add(image);



          photo_add11 .addActionListener( new  ActionListener() {                       // photo add action
              @Override
              public void actionPerformed (ActionEvent e) {
                  if( e.getSource() == photo_add11 )
                  {
                     String s = JOptionPane.showInputDialog("enter your image");
                       image1 = new ImageIcon(getClass().getResource(s));
                     tmp1.setIcon(image1);

                      String s1 = JOptionPane.showInputDialog("enter your image name and price");

                      tmp2.setText("                                        " +s1);

                      tmp2.setFont(new Font("Arial",Font.BOLD,16));
                      tmp2.setForeground(Color.WHITE);
                      image.setVisible(true);
                  }
              }
          }

          );

                                                                                       // save_changes panel

          JPanel save_changes_panel =new JPanel(new FlowLayout(FlowLayout.CENTER));
          save_changes_panel.setPreferredSize(new Dimension(220,130));
          save_changes_panel.setBackground(Color.GRAY);
          view3.add(save_changes_panel,BorderLayout.WEST);




          JButton Discard_Changes = new JButton("Discard Changes");                     // Discard Changes button
          Discard_Changes.setForeground(Color.WHITE);
          Discard_Changes.setBackground(Color.LIGHT_GRAY);
          Discard_Changes.setFont(new Font("Arial",Font.BOLD,18));

          save_changes_panel.add(Discard_Changes);

                                                                                        // Discard Changes action
          Discard_Changes.addActionListener( new  ActionListener() {
                                         @Override
                                         public void actionPerformed (ActionEvent e) {
                                             if( e.getSource() == Discard_Changes)
                                             {
                                                 image.setVisible(false);
                                                view3.setVisible(false);
                                                main_panel1.setVisible(true);

                                             }
                                         }
                                     }

          );






          JButton save_changes = new JButton("   Save Changes   ");                       // save changes button
          save_changes.setForeground(Color.WHITE);
          save_changes.setBackground(Color.LIGHT_GRAY);
          save_changes.setFont(new Font("Arial",Font.BOLD,18));

          save_changes_panel.add(save_changes);


                                                                                  // save changes button
          save_changes.addActionListener( new  ActionListener() {
              @Override
              public void actionPerformed (ActionEvent e) {
                  if( e.getSource() == save_changes)
                  {
                       image.setVisible(true);
                      JOptionPane.showMessageDialog(null,"Added image successfully");
                  }
              }
          }

          );


          JButton go_back = new JButton("      Go back      ");                  // go_back button
          go_back.setForeground(Color.WHITE);
          go_back.setBackground(Color.LIGHT_GRAY);
          go_back.setFont(new Font("Arial",Font.BOLD,18));

          save_changes_panel.add(go_back);



          go_back.addActionListener( new  ActionListener() {
              @Override
              public void actionPerformed (ActionEvent e) {
                  if( e.getSource() ==go_back)
                  {

                      view3.setVisible(false);
                      main_panel1.setVisible(true);
                  }
              }
          }

          );








      }



}
