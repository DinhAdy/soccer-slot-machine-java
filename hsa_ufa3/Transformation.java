
package hsa_ufa3;
import java.awt.*;
import java.util.ArrayList;

public class Transformation{

   private ArrayList<TransformedObject> myObjects;   
   
   public Transformation(){
      myObjects = new ArrayList<TransformedObject>();   
   }    
          
   public void translate(Object obj, double tx, double ty) {
      TransformedObject tObj = getOrCreateTransformedObject(obj);
      tObj.translate(tx, ty);
   }      
         
   public void rotate(Object obj, double degrees, double x, double y) {
      TransformedObject tObj = getOrCreateTransformedObject(obj);
      tObj.rotate(degrees, x, y);
   }
   
   public void scale(Object obj, double sx, double sy) {
      TransformedObject tObj = getOrCreateTransformedObject(obj);
      tObj.scale(sx, sy);
   }

   public void shear(Object obj, double shx, double shy) {
      TransformedObject tObj = getOrCreateTransformedObject(obj);
      tObj.shear(shx, shy);
   }

      
   public TransformedObject getOrCreateTransformedObject(Object obj) {
      for (int i = 0; i < myObjects.size(); i++){
        if (myObjects.get(i).obj.equals(obj)){
            return myObjects.get(i);
         }
      }
      TransformedObject newObj = new TransformedObject(obj);
      myObjects.add(newObj);
      return newObj;
   }    
      
   
   public void removeShape(Object obj){
      int loc = -1;
      for (int i = 0; i < myObjects.size(); i++){
         if (myObjects.get(i).obj == obj){
            myObjects.remove(i);
            break;
         }
      }
   }          
         
}

