
import javax.swing.JOptionPane;
import java.util.HashMap;
import java.util.ArrayList;
import java.util.Random;
import javax.swing.ButtonGroup;
import javax.swing.ButtonModel;
import java.io.*;

public class Logic {
        public static HashMap<String, String> terapeutico =new HashMap();
        public static HashMap<String, String> mecanismo =new HashMap();
        public static HashMap<String, String> quimica =new HashMap();
        public static HashMap<String, String> organico =new HashMap();
        public static ArrayList<String> ter=new ArrayList();
        public static ArrayList<String> mec=new ArrayList();
        public static ArrayList<String> qui=new ArrayList();
        public static ArrayList<String> org=new ArrayList();
        public static Quiz quiz= new Quiz();
        public static QuizP1 qui1= new QuizP1();
        public static  QuizP2 qui2= new QuizP2();
        public static  QuizP3 qui3= new QuizP3();
        public static QuizP4 qui4= new QuizP4();
        public static QuizP5 qui5= new QuizP5();
        public static int ban=0;
        public static int cont;
        public static QuizP1 qp1= new QuizP1();
        public static Respuestas resp1=new Respuestas();
        public static Resp1p1 resp2=new Resp1p1();
        public static Resp1p2 resp3=new Resp1p2();
        File answer=new File("ans.txt");
        
        public static File Fmecha=new File("Fmecanismo.txt");
        public static File Fterapeutic=new File("Fterapeutico.txt");
        public static File Fquimic=new File("Fquimica.txt");
        public static File Forganic=new File("Forganico.txt");
        //Pasar las respuestas de los farmacos a un archivo de texto para ahi agregar mas
        //BufferedWriter bw = new BufferedWriter(fw);
        //FileWriter answ= new FileWriter();
        public static String 
                R1="b) Para aliviar el dolor severo, especialmente en cuidados paliativos.",
                R2="c) Es un opioide usado para tratar el dolor moderado y la tos.",
                R3,
                R4,
                R5,
                R6,
                R7,
                R8,
                R9,
                R10,
                R11,
                R12,
                R13,
                R14,
                R15,
                R16,
                R17,
                R18,
                R19,
                R20,
                R21,
                R22,
                R23,
                R24,
                R25,
                R26,
                R27,
                R28,
                R29,
                R30,
                R31,
                R32,
                R33,
                R34,
                R35,
                R36,
                R37,
                R38;
      
    public static String getStrg(ButtonGroup group) {
        ButtonModel selectedModel = group.getSelection();
        if (selectedModel != null) {
            return selectedModel.getActionCommand();
           
        }
        return null;
    }
   
    public static boolean valida(String cad){
    if(cad.indexOf("+")!=-1||cad.indexOf("|")!=-1||cad.indexOf("°")!=-1||cad.indexOf("¬")!=-1||cad.indexOf("!")!=-1
            ||cad.indexOf("\"")!=-1||cad.indexOf("#")!=-1||cad.indexOf("$")!=-1||cad.indexOf("%")!=-1||cad.indexOf("&")!=-1
            ||cad.indexOf("/")!=-1||cad.indexOf("(")!=-1||cad.indexOf(")")!=-1||cad.indexOf("=")!=-1||cad.indexOf("?")!=-1
            ||cad.indexOf("'")!=-1||cad.indexOf("\\")!=-1||cad.indexOf("¡")!=-1||cad.indexOf("¿")!=-1||cad.indexOf("´")!=-1
            ||cad.indexOf("¨")!=-1||cad.indexOf("*")!=-1||cad.indexOf("~")!=-1||cad.indexOf("]")!=-1||cad.indexOf("}")!=-1
            ||cad.indexOf("`")!=-1||cad.indexOf("{")!=-1||cad.indexOf("[")!=-1||cad.indexOf("^")!=-1||cad.indexOf(";")!=-1
            ||cad.indexOf(",")!=-1||cad.indexOf(".")!=-1||cad.indexOf(":")!=-1||cad.indexOf("-")!=-1||cad.indexOf("_")!=-1
            ||cad.indexOf("<")!=-1||cad.indexOf(">")!=-1||cad.indexOf("@")!=-1){
         JOptionPane.showMessageDialog(null, "Error, no se permiten caracteres diferentes al abecedario","ERROR",JOptionPane.ERROR_MESSAGE);
        return true;
    }else if(cad.isEmpty()){
         JOptionPane.showMessageDialog(null, "Ingrese al menos un caracter ","SUGERENCIA",JOptionPane.WARNING_MESSAGE);
         return true;
    }else if(cad.matches("[0-9]*")){
         JOptionPane.showMessageDialog(null, "Sugerencia, debe insertar por lo menos con una letra del abecedario","SUGERENCIA",JOptionPane.WARNING_MESSAGE);
         return true;
    }
    return false;
}
    
    public static int validaNew(String cad){
    if(cad.indexOf("+")!=-1||cad.indexOf("|")!=-1||cad.indexOf("°")!=-1||cad.indexOf("¬")!=-1||cad.indexOf("!")!=-1
            ||cad.indexOf("\"")!=-1||cad.indexOf("#")!=-1||cad.indexOf("$")!=-1||cad.indexOf("%")!=-1||cad.indexOf("&")!=-1
            ||cad.indexOf("/")!=-1||cad.indexOf("(")!=-1||cad.indexOf(")")!=-1||cad.indexOf("=")!=-1||cad.indexOf("?")!=-1
            ||cad.indexOf("'")!=-1||cad.indexOf("\\")!=-1||cad.indexOf("¡")!=-1||cad.indexOf("¿")!=-1||cad.indexOf("´")!=-1
            ||cad.indexOf("¨")!=-1||cad.indexOf("*")!=-1||cad.indexOf("~")!=-1||cad.indexOf("]")!=-1||cad.indexOf("}")!=-1
            ||cad.indexOf("`")!=-1||cad.indexOf("{")!=-1||cad.indexOf("[")!=-1||cad.indexOf("^")!=-1||cad.indexOf(";")!=-1
            ||cad.indexOf(",")!=-1||cad.indexOf(".")!=-1||cad.indexOf(":")!=-1||cad.indexOf("-")!=-1||cad.indexOf("_")!=-1
            ||cad.indexOf("<")!=-1||cad.indexOf(">")!=-1||cad.indexOf("@")!=-1){
        return 1;
    }else if(cad.isEmpty()){
         return -1;
    }else if(cad.matches("[0-9]*")){
         return 0;
    }
    return 2;
}
    public static void haceM(){
     
     cont=0;
       for(int i=0;i< mecanismo.size();i++){
           cont++;
           String farm=mec.get(i);
           String valor=mecanismo.get(farm);
           System.out.println(farm);
           String respuesta=JOptionPane.showInputDialog(null,valor).toLowerCase().replace(" ", "");
           if(!valida(respuesta)){
                if(!respuesta.equals("salir")){
                     if(respuesta.equals(farm)){
                       JOptionPane.showMessageDialog(null, "Haz acertado \""+farm.toUpperCase()+"\" es la respuesta correcta");
                     }else
                         JOptionPane.showMessageDialog(null, "El farmaco \""+respuesta+"\" es incorrecto, el farmaco correcto es \""+farm.toUpperCase()+"\"","ERROR",JOptionPane.ERROR_MESSAGE);
                }else
                    break;
            }else{
               i--;
           }
       }
       if(cont==mecanismo.size()){
           JOptionPane.showMessageDialog(null, "Haz terminado el repaso, espero y hallas aprendido mucho");
       }
    }
    public static void haceT(){
    cont=0;
       for(int i=0;i< terapeutico.size();i++){
           cont++;
           String farm=ter.get(i);
           String valor=terapeutico.get(farm);
           System.out.println(farm);
           String respuesta=JOptionPane.showInputDialog(null,valor).toLowerCase().replace(" ", "");
                if(!valida(respuesta)){
                     if(!respuesta.equals("salir")){
                          if(respuesta.equals(farm)){
                            JOptionPane.showMessageDialog(null, "Haz acertado \""+farm.toUpperCase()+"\" es la respuesta correcta");
                          }else
                              JOptionPane.showMessageDialog(null, "El farmaco \""+respuesta+"\" es incorrecto, el farmaco correcto es \""+farm.toUpperCase()+"\"","ERROR",JOptionPane.ERROR_MESSAGE);
                     }else
                         break;
                 }else{
                    i--;
                 }
       }
       if(cont==terapeutico.size()){
           JOptionPane.showMessageDialog(null, "Haz terminado el repaso, espero y hallas aprendido mucho");
       }
    }
    public static void rand(){
        Random random=new Random();
        
        int rando=random.nextInt(4)+1;
        switch(rando){
            case 1://terapeutico
                int rt=random.nextInt(38);
                String palabra=ter.get(rt);
                haceRan(terapeutico,ter,palabra);
                break;
            case 2://mecanismo
                int rm=random.nextInt(15);
                palabra=mec.get(rm);
                haceRan(mecanismo,mec,palabra);
                
                break;
            case 3://quimica
                int rq=random.nextInt(6);
                palabra=qui.get(rq);
                haceRan(quimica,qui,palabra);
                
                break;
            case 4://organico
                int ro=random.nextInt(6);
                palabra=org.get(ro);
                haceRan(organico,org,palabra);
                break;
            
        }
        
    
    
    }
    public boolean Seleccion(ButtonGroup group) {
        return group.getSelection() != null;
    }
    
    public static void haceRan(HashMap<String, String> map,ArrayList Arr, String palabra){
        
           String valor=map.get(palabra);
           System.out.println(palabra);
           String respuesta=JOptionPane.showInputDialog(null,valor).toLowerCase().replace(" ", "");
           if(!valida(respuesta)){
                if(!respuesta.equals("salir")){
                    ban=0;
                     if(respuesta.equals(palabra)){
                       JOptionPane.showMessageDialog(null, "Haz acertado \""+respuesta.toUpperCase()+"\" es la respuesta correcta");
                     }else
                         JOptionPane.showMessageDialog(null, "El farmaco \""+respuesta+"\" es incorrecto, el farmaco correcto es \""+palabra.toUpperCase()+"\"","ERROR",JOptionPane.ERROR_MESSAGE);
                }else{
                ban=1;
                }
           }
       
    
    }
    public static void haceO(){
    cont=0;
       for(int i=0;i< organico.size();i++){
           cont++;
           String farm=org.get(i);
           String valor=organico.get(farm);
           System.out.println(farm);
           String respuesta=JOptionPane.showInputDialog(null,valor).toLowerCase().replace(" ", "");
           if(!valida(respuesta)){
                if(!respuesta.equals("salir")){
                     if(respuesta.equals(farm)){
                       JOptionPane.showMessageDialog(null, "Haz acertado \""+farm.toUpperCase()+"\" es la respuesta correcta");
                     }else
                         JOptionPane.showMessageDialog(null, "El farmaco \""+respuesta+"\" es incorrecto, el farmaco correcto es \""+farm.toUpperCase()+"\"","ERROR",JOptionPane.ERROR_MESSAGE);
                }else
                    break;
            }else{
               i--;
           }
       }
       if(cont==organico.size()){
           JOptionPane.showMessageDialog(null, "Haz terminado el repaso, espero y hallas aprendido mucho");
       }
    
    }
    public static void haceQ(){
       cont=0;
       for(int i=0;i< quimica.size();i++){
           cont++;
           String farm=qui.get(i);
           String valor=quimica.get(farm);
           System.out.println(farm);
           String respuesta=JOptionPane.showInputDialog(null,valor).toLowerCase().replace(" ", "");
           if(!valida(respuesta)){
                if(!respuesta.equals("salir")){
                     if(respuesta.equals(farm)){
                       JOptionPane.showMessageDialog(null, "Haz acertado \""+farm.toUpperCase()+"\" es la respuesta correcta");
                     }else
                         JOptionPane.showMessageDialog(null, "El farmaco \""+respuesta+"\" es incorrecto, el farmaco correcto es \""+farm.toUpperCase()+"\"","ERROR",JOptionPane.ERROR_MESSAGE);
                }else
                    break;
            }else{
               i--;
           }
       }
       if(cont==quimica.size()){
           JOptionPane.showMessageDialog(null, "Haz terminado el repaso, espero y hallas aprendido mucho");
       }
    }
    public static void InicializaListas(){
        iniciaT();
        iniciaM();
        iniciaQ();
        iniciaO();
    }
public static void iniciaT(){
    terapeutico.put("morfina", "Es un opioide utilizado para aliviar el dolor severo,\nespecialmente en cuidados paliativos.");
    terapeutico.put("codeína", "Es un opioide usado para tratar el dolor moderado\ny la tos, disponible en jarabes y tabletas.");
    terapeutico.put("fentanilo", "Es un opioide potente para el dolor severo, utilizado\ncomúnmente en anestesia y cuidados paliativos.");
    terapeutico.put("ibuprofeno", "Es un AINE para aliviar el dolor, la fiebre y\nla inflamación, disponible en tabletas y gel.");
    terapeutico.put("aspirina", "Es un AINE que reduce el dolor, la fiebre y previene coágulos, también usado para prevención de ataques cardíacos.");
    terapeutico.put("naproxeno", "Es un AINE utilizado para el dolor, la fiebre\ny la inflamación, eficaz para el alivio prolongado.");
    terapeutico.put("penicilinas", "Son antibióticos que combaten infecciones bacterianas,\nefectivos contra muchas bacterias gram-positivas.");
    terapeutico.put("amoxicilina", "Es una penicilina usada para infecciones bacterianas\ncomunes como otitis y sinusitis.");
    terapeutico.put("penicilina", "Es un antibiótico que trata diversas infecciones\nbacterianas, particularmente infecciones estreptocócicas.");
    terapeutico.put("penicilinag", "Es una forma de penicilina para infecciones bacterianas\ngraves, administrada por vía intravenosa.");
    terapeutico.put("cefalexina", "Es una cefalosporina usada para tratar infecciones\nbacterianas, especialmente del tracto respiratorio y piel.");
    terapeutico.put("ceftriaxona", "Es una cefalosporina para infecciones bacterianas graves,\nfrecuentemente usada en infecciones hospitalarias.");
    terapeutico.put("eritromicina", "Es un macrólido para infecciones bacterianas\ny acné severo,\ntambién usado para infecciones respiratorias.");
    terapeutico.put("azitromicina", "Es un macrólido utilizado para diversas infecciones\nbacterianas, famoso por su uso en infecciones respiratorias y de transmisión sexual.");
    terapeutico.put("ciprofloxacino", "Es una quinolona usada para infecciones bacterianas graves,\ncomo las del tracto urinario y respiratorio.");
    terapeutico.put("levofloxacino", "Es una quinolona para infecciones respiratorias y\nurinarias, también eficaz contra la neumonía y bronquitis.");
    terapeutico.put("fluconazol", "Es un antifúngico usado para infecciones por hongos y levaduras, particularmente candidiasis.");
    terapeutico.put("itraconazol", "Es un antifúngico para infecciones fúngicas sistémicas, también usado para tratar onicomicosis.");
    terapeutico.put("anfotericinab", "Es un polieno usado para infecciones fúngicas graves, administrado generalmente por vía intravenosa.");
    terapeutico.put("nistatina", "Es un polieno utilizado para infecciones fúngicas tópicas y candidiasis oral.");
    terapeutico.put("ritonavir", "Es un antiviral usado en el tratamiento del VIH, también mejora la eficacia de otros antivirales.");
    terapeutico.put("lopinavir", "Es un antiviral combinado con ritonavir para el VIH, inhibe la replicación del virus.");
    terapeutico.put("zidovudina", "Es un antiviral usado en el tratamiento del VIH, uno de los primeros medicamentos aprobados para el VIH.");
    terapeutico.put("lamivudina", "Es un antiviral para el VIH y la hepatitis B, frecuentemente combinado con otros antirretrovirales.");
    terapeutico.put("enalapril", "Es un IECA usado para tratar la hipertensión y la insuficiencia cardíaca, mejora la función cardíaca.");
    terapeutico.put("captopril", "Es un IECA para la hipertensión y la insuficiencia cardíaca, tiene un inicio de acción rápido.");
    terapeutico.put("losartán", "Es un ARA II utilizado para la hipertensión y la insuficiencia\ncardíaca, también protege los riñones en diabéticos.");
    terapeutico.put("valsartán", "Es un ARA II para la hipertensión y la insuficiencia cardíaca,\nreduce el riesgo de hospitalización por insuficiencia cardíaca.");
    terapeutico.put("metoprolol", "Es un betabloqueador usado para la hipertensión y\nproblemas cardíacos, también reduce la frecuencia cardíaca.");
    terapeutico.put("propranolol", "Es un betabloqueador para hipertensión, ansiedad y migrañas,\ntambién utilizado en el tratamiento del temblor esencial.");
    terapeutico.put("furosemida", "Es un diurético usado para tratar la hipertensión y el edema, eficaz para eliminar el exceso de líquido.");
    terapeutico.put("hidroclorotiazida", "Es un diurético para la hipertensión y el edema, frecuentemente combinado con otros antihipertensivos.");
    terapeutico.put("fluoxetina", "Es un ISRS usado para la depresión, ansiedad y otros trastornos,\nconocido por tratar el trastorno obsesivo-compulsivo.");
    terapeutico.put("sertralina", "Es un ISRS para la depresión, ansiedad y otros trastornos, también\neficaz en el tratamiento del trastorno de estrés postraumático.");
    terapeutico.put("amitriptilina","Es un antidepresivo tricíclico usado para la depresión y el dolor neuropático,\ntambién ayuda en la migraña crónica.");
    terapeutico.put("nortriptilina", "Es un antidepresivo tricíclico para la depresión y el\ndolor neuropático, menos sedante que la amitriptilina.");
    terapeutico.put("fenelzina", "Es un IMAO usado para la depresión resistente, requiere una dieta baja en tiramina.");
    terapeutico.put("tranilcipromina", "Es un IMAO para la depresión resistente, conocido por su rápido inicio de acción.");
    ter.add("morfina");
    ter.add("codeína");
    ter.add("fentanilo");
    ter.add("ibuprofeno");
    ter.add("aspirina");
    ter.add("naproxeno");
    ter.add("penicilinas");
    ter.add("amoxicilina");
    ter.add("penicilina");
    ter.add("penicilinag");
    ter.add("cefalexina");
    ter.add("ceftriaxona");
    ter.add("eritromicina");
    ter.add("azitromicina");
    ter.add("ciprofloxacino");
    ter.add("levofloxacino");
    ter.add("fluconazol");
    ter.add("itraconazol");
    ter.add("anfotericinab");
    ter.add("nistatina");
    ter.add("ritonavir");
    ter.add("lopinavir");
    ter.add("zidovudina");
    ter.add("lamivudina");
    ter.add("enalapril");
    ter.add("captopril");
    ter.add("losartán");
    ter.add("valsartán");
    ter.add("metoprolol");
    ter.add("propranolol");
    ter.add("furosemida");
    ter.add("hidroclorotiazida");
    ter.add("fluoxetina");
    ter.add("sertralina");
    ter.add("amitriptilina");
    ter.add("nortriptilina");
    ter.add("fenelzina");
    ter.add("tranilcipromina");
}

public static void hactxt(HashMap x,ArrayList y,File archiv){
   String clave="",descrip="";
   

try{
    FileWriter fwrite = new FileWriter(archiv);
            BufferedWriter bwrite =  new BufferedWriter(fwrite);
   for(int i=0;i<x.size();i++){
       clave=(String)y.get(i);
       descrip=(String)x.get(clave);
        
            
            bwrite.write(clave + "|" + descrip);
            bwrite.newLine(); // Para que el próximo registro esté en una nueva línea

            
        
    }
   bwrite.close();
   fwrite.close();
   }catch(Exception e){
         JOptionPane.showMessageDialog(null, "ERROR");
        }
}
public static void hacet(){
    hactxt(mecanismo,mec,Fmecha);
    hactxt(terapeutico,ter,Fterapeutic);
    hactxt(quimica,qui,Fquimic);
    hactxt(organico,org,Forganic);
}
public static void iniciaM() {
    mecanismo.put("enalapril", "Es un IECA usado para tratar la hipertensión y la insuficiencia cardíaca, mejora la función cardíaca.");
    mecanismo.put("captopril", "Es un IECA para la hipertensión y la insuficiencia cardíaca, tiene un inicio de acción rápido.");
    mecanismo.put("lisinopril", "Es un IECA utilizado para la hipertensión y la\ninsuficiencia cardíaca, ayuda a prevenir complicaciones renales en diabéticos.");
    mecanismo.put("amlodipino", "Es un bloqueador de los canales de calcio, utilizado para tratar la hipertensión y la angina de pecho.");
    mecanismo.put("nifedipino", "Es un bloqueador de los canales de calcio, efectivo para la hipertensión y\nla angina, especialmente en hipertensión severa.");
    mecanismo.put("verapamilo", "Es un bloqueador de los canales de calcio, usado para la hipertensión, arritmias y angina.");
    mecanismo.put("metoprolol", "Es un betabloqueador usado para la hipertensión y problemas cardíacos,\ntambién reduce la frecuencia cardíaca.");
    mecanismo.put("atenolol", "Es un betabloqueador utilizado para la hipertensión y la angina,\ncon menos efectos secundarios en el sistema nervioso central.");
    mecanismo.put("propranolol", "Es un betabloqueador para hipertensión, ansiedad y migrañas,\ntambién utilizado en el tratamiento del temblor esencial.");
    mecanismo.put("ranitidina", "Es un antagonista de los receptores H2, utilizado para reducir la acidez estomacal y tratar úlceras.");
    mecanismo.put("famotidina", "Es un antagonista de los receptores H2, efectivo para\nreducir la producción de ácido gástrico y tratar el reflujo.");
    mecanismo.put("cimetidina", "Es un antagonista de los receptores H2, usado para reducir la\nacidez estomacal, interactúa con muchos otros medicamentos.");
    mecanismo.put("omeprazol", "Es un inhibidor de la bomba de protones, usado para tratar el reflujo gastroesofágico y las úlceras pépticas.");
    mecanismo.put("esomeprazol", "Es un inhibidor de la bomba de protones, similar al omeprazol, pero con una acción prolongada.");
    mecanismo.put("lansoprazol", "Es un inhibidor de la bomba de protones, utilizado para tratar\nel reflujo gastroesofágico y las úlceras, disponible en forma de cápsulas y granulado.");
    mec.add("enalapril");
    mec.add("captopril");
    mec.add("lisinopril");
    mec.add("amlodipino");
    mec.add("nifedipino");
    mec.add("verapamilo");
    mec.add("metoprolol");
    mec.add("atenolol");
    mec.add("propranolol");
    mec.add("ranitidina");
    mec.add("famotidina");
    mec.add("cimetidina");
    mec.add("omeprazol");
    mec.add("esomeprazol");
    mec.add("lansoprazol");
    
}

public static void iniciaQ() {
    quimica.put("diazepan", "Es una benzodiacepina usada para la ansiedad, el insomnio y los espasmos musculares.");
    quimica.put("lorazepan", "Es una benzodiacepina para la ansiedad y el insomnio, también\nusado como premedicación antes de procedimientos médicos.");
    quimica.put("alprazolam", "Es una benzodiacepina para la ansiedad y el trastorno de pánico, conocido por su acción rápida.");
    quimica.put("sulfametoxazol", "Es una sulfonamida utilizada en combinación con trimetoprima para infecciones bacterianas.");
    quimica.put("sulfadiazina", "Es una sulfonamida usada para tratar infecciones bacterianas y en el manejo de quemaduras.");
    quimica.put("sulfasalazina", "Es una sulfonamida utilizada en el tratamiento de la colitis ulcerosa y la artritis reumatoide.");
    qui.add("diazepan");
    qui.add("lorazepan");
    qui.add("alprazolam");
    qui.add("sulfametoxazol");
    qui.add("sulfadiazina");
    qui.add("sulfasalazina");
}

    
public static void iniciaO() {
    organico.put("haloperidol", "Es un antipsicótico utilizado para el tratamiento de la esquizofrenia y trastornos psicóticos.");
    organico.put("risperidona", "Es un antipsicótico usado para la esquizofrenia y\nel trastorno bipolar, también para irritabilidad en el autismo.");
    organico.put("carbamazepina", "Es un antiepiléptico usado para el tratamiento de convulsiones y neuralgia del trigémino.");
    organico.put("valproato", "Es un antiepiléptico utilizado para convulsiones, trastorno bipolar y prevención de migrañas.");
    organico.put("warfarina", "Es un anticoagulante que previene la formación de coágulos sanguíneos, requiere monitoreo regular de INR.");
    organico.put("heparina", "Es un anticoagulante usado en la prevención y tratamiento de trombosis y embolias, administrado por inyección.");
    organico.put("amiodarona", "Es un antiarrítmico usado para el tratamiento de arritmias ventriculares y supraventriculares graves.");
    organico.put("lidocaína", "Es un anestésico local y antiarrítmico utilizado para anestesia local y el tratamiento de arritmias cardíacas.");
    organico.put("salbutamol", "Es un broncodilatador utilizado para aliviar el broncoespasmo\nen el asma y la EPOC, conocido como inhalador de rescate.");
    organico.put("ipratropio", "Es un broncodilatador anticolinérgico usado para el tratamiento del EPOC y el asma, mejora la respiración.");
    organico.put("budesonida", "Es un corticosteroide inhalado utilizado para el tratamiento\ndel asma y la EPOC, reduce la inflamación de las vías respiratorias.");
    organico.put("fluticasona", "Es un corticosteroide inhalado para el asma y la rinitis alérgica,\nreduce la inflamación y la secreción de moco.");
    org.add("haloperidol");
    org.add("risperidona");
    org.add("carbamazepina");
    org.add("valproato");
    org.add("warfarina");
    org.add("heparina");
    org.add("amiodarona");
    org.add("lidocaína");
    org.add("salbutamol");
    org.add("ipratropio");
    org.add("budesonida");
    org.add("fluticasona");
}

}
