package engine;

/* Create by Rizqon Nauval Zaloni
* More about me? find me in:
* GitHub : https://github.com/rizvalni9
* Instagram : https://instagram.com/iamnovalz3
* Linkedin : https://linkedin.com/in/rizqonnauvalzaloni
*/

/**
 * Content : MENU ORDER DENGAN PENYIMPANAN DATA KE FILE FORMAT CSV
 **/
import java.io.File;//untuk membuat objek yang dimana file penyimpanan data dibuat menggunakan kelas File
import java.io.FileWriter;//untuk membuat objek yang dimana data yang disimpan ke array akan dipindahkan ke file penyimpanan data
import java.io.IOException;//untuk memberikan pesan error jika ada kesalahan dalam penyimpanan data ke file
import java.io.FileNotFoundException;//untuk memberikan pesan error jika file penyimpanan tidak ditemukan
import java.util.Scanner;//untuk membuat objek yang dimana dapat mengambil data apapun secara langsung
import java.util.ArrayList;//untuk menyimpan ragam data, jadi nantinya ada perubahan data yang diinginkan
import java.util.List;

final class thisCore {//saya menempatkan kelas ini final yang artinya tidak dapat diturunkan ke kelas apapun.

    File objCreateFile = new File("src/dwallet/dataBucks.csv");//membuat objek dengan nama objCreateFile dari kelas File beserta parameter nama file penyimpanan data yang akan dibuat
    Scanner ipt = new Scanner(System.in);//buat objek dari kelas Scanner dengan nama ipt
    int iptpie,iptnum;
    String iptnm;
    char cfrmCustom,cfrmSelect;
    ArrayList <String> name = new ArrayList();
    ArrayList <Integer> price = new ArrayList();
    ArrayList <Integer> record = new ArrayList();
    
    private void inCustomeMenu(){
        try{
            if(objCreateFile.exists()==false){//mengecek kondisi apakah file tersebut ditemukan atau tidak, kasus ini jika tidak maka membuat file dan input data baru
                System.out.println("Tambahkan daftar menu anda!");
                System.out.print("============Press Enter===========");
                ipt.nextLine();//digunakan untuk melanjutkan kode dari "Press Enter" setelah selesai tampil ketika di tekan Enter dan pindah ke baris baru
                do{
                    System.out.print("Nama Produk : ");
                    iptnm = ipt.nextLine();
                    name.add(iptnm);
                    System.out.print("Harga :");
                    iptpie = ipt.nextInt();
                    price.add(iptpie);
                    System.out.println("Ada yang lain? [Y/N]");
                    cfrmCustom = Character.toUpperCase(ipt.next().charAt(0));//toUpperCase digunakan untuk membesarkan huruf y/n ketika kita mengetiknya dengan huruf kecil
                    ipt.nextLine();//digunakan untuk melanjutkan kode dari hasil inputan konfirmasi "Y/N" setelah sesinya berakhir dan pindah ke baris baru
                }while(cfrmCustom!='N');
                FileWriter objWriteAfile = new FileWriter(objCreateFile);//buat objek dengan nama objWriteFile beserta parameter yang berisi posisi file penyimpanan yang telah dideklaraasikan di objCreateFile
                //*objWriteAfile.write("No;Nama Produk;Harga"+"\n");//digunakan untuk mengisi nama kolom tabel di file penyimpanan*
                for(int loop=0;loop<name.size();loop++){//data yang diinput beberapa kali sebelumnya maka sebanyak itulah data akan mengisi ke file penyimpanan
                    objWriteAfile.write(loop+";"+name.get(loop)+";"+price.get(loop)+"\n");
                }
                objWriteAfile.close();//digunakan untuk mengakhiri sesi pengisian konten ke file penyimpanan
            }else{//jika file penyimpanan ada maka tampilkan tabel menu dari file penyimpanan
                listMenu();
            }
        }catch(IOException msg){
            msg.getCause();
        }
    }
    
    private void listMenu(){
        record.clear();
        name.clear();
        price.clear();
        System.out.println("Daftar Menu Pilihan");
        System.out.println("|-+-+|-+-+-+-+-+-+-+-+|-+-+-+-+-+-+-+|");//method println ini untuk menampilkan teks biasa (String) lalu setelah selesai tampil maka ia akan pindah ke baris baru
        System.out.printf("|%-4s|%-16s|%14s|%n","No","Menu","Harga");//method printf tersebut berguna memberikan teks kolom tabel beserta formatnya (tampil String dan lebar 7 begitu seterusnya sesuai tertera)
        System.out.println("|-+-+|-+-+-+-+-+-+-+-+|-+-+-+-+-+-+-+|");
        try{
            String bucks, queue, nameProduct, priceProduct, datax[];
            Scanner dataReading = new Scanner(objCreateFile);//buat objek dengan nama dataReading dengan parameter objCreateFile yang berisi jalur file. Kode ini membaca isian data yang ada di file penyimpanan
            while(dataReading.hasNextLine()){//kode ini mengulang membaca data baris per baris didalam file penyimpanan-
                bucks = dataReading.nextLine();//-kemudian data ditemukan baris per baris oleh dataReading, diberikan ke variable bucks
                datax = bucks.split(";");//digunakan untuk memisahkan antar data, dalam kasus ini data dipisahkan dengan tanda ";"(e.g: a;b;c maka mengembalikan String array "a","b","c")

                {//blok ini untuk memasukkan data ke beberapa variable dari variable array datax
                    queue = datax[0].trim();
                    nameProduct = datax[1].trim();
                    priceProduct = datax[2].trim();
                    System.out.printf("|%-4s|%-16s|%14s|%n",queue,nameProduct,priceProduct);
                }
                
                {/*blok ini untuk memasukkan data dari variable array penyimpanan data untuk pemilihan menu yang akan di order*/
                    record.add(Integer.valueOf(datax[0].trim()));
                    name.add(datax[1].trim());
                    price.add(Integer.valueOf(datax[2].trim()));
                }
            }
            System.out.println("|-+-+|-+-+-+-+-+-+-+-+|-+-+-+-+-+-+-+|");
        }catch(FileNotFoundException msg){
            msg.getCause();
        }
        inSelectMenu();
    }
    
    private void inSelectMenu(){
        List ordered = new ArrayList(4);
        try{        
            do{
                System.out.print("Pilihan anda(Max 5)? ");
                iptnum = ipt.nextInt();
                switch(iptnum){
                    case 1 :
                        ordered.add(name.get(iptnum)+" : "+price.get(iptnum));
                    break;
                    case 2 :
                        ordered.add(name.get(iptnum)+" : "+price.get(iptnum));
                    break;    
                    case 3 :
                        ordered.add(name.get(iptnum)+" : "+price.get(iptnum));
                    break;
                    case 4 :
                        ordered.add(name.get(iptnum)+" : "+price.get(iptnum));
                    break;
                    case 5 :
                        ordered.add(name.get(iptnum)+" : "+price.get(iptnum));
                    break;
                }
            System.out.println("Ada yang lain[Y/N]?");
            cfrmSelect = Character.toUpperCase(ipt.next().charAt(0));
            ipt.nextLine();
            }while(cfrmSelect=='Y');
            System.out.println("Menu Terorder :");
            for(int loop = 0;loop<ordered.size();loop++){
                System.out.println(ordered.get(loop));
            }
        }catch(Exception msg){
            System.out.println("Order dibatalkan maksimal 5");
        }
    }
    
    private thisCore(){
        inCustomeMenu();
    }
    public static void main(String[]args){
        thisCore start = new thisCore();
    }
}
