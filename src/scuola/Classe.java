package scuola;
import prj.scuola.*;
import prjstudente.*;
import prjscuola.*;
import prjmateria.*;

/**
 *
 * @author muhamed.ibraimi
 */
public class Classe {
    private Studente[] studente;
    private Professore[] prof;
    
    public Classe(Studente[] studente, Professore[] prof){
        for(int i = 0; i<prof.length;i++){
            this.prof[i]=prof[i];
        }
        for(int i = 0; i<studente.length;i++){
            this.studente[i]=studente[i];
        }
    }
    public String toString(){
        String txt= "";
        for (int i=0; i<studente.length;i++){
            txt+=""+ studente[i].toString();
        }
        for(int i= 0; i<prof.length;i++){
            txt+=" "+ prof[i];
        }
        return txt;
    }
}
