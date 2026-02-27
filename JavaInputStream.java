import java.io.*;
public class JavaInputStream{
public static void main(String args[]){
if (args.length != 1){
System.err.println ("Syntax - FileInputStreamDemofile");
return;
}
try
{
// Membuat input stream yang membaca dr file 
InputStream fileInput = new FileInputStream
( args[0] );
int data = fileInput.read(); // Baca byte ke 1
while (data != -1) // ulangi : hingga end of file (EOF) dicapai
{
System.out.write ( data ); // menampilkan byte data ke console
data = fileInput.read(); // baca byte berikutnya
}
fileInput.close(); // Close the file
}
catch (IOException ioe){
    
System.err.println ("I/O error - " + ioe);
}
}}