package Grafipel_do_pacu;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Aplicacao {
    public static void main(String[] args) {
        Pessoa []p =  new Pessoa[2];
        livro []l =  new livro[3];


        p[0] = new Pessoa ("Pietro", "M", 17);
        p[1] = new Pessoa ("Isabele", "F", 18);


        l[0] = new livro ("Café com Deus Pai", "Junior Rostirola", 424, p[0]);
        l[1] = new livro("Livro de Mormon", "Joseph Smith",840,p[1]);


        l[0].abrir();
        l[0].folhear(423);
        System.out.println(l[0].Detalhes());
    }
}
