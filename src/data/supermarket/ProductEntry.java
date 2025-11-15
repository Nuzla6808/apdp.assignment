/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package data.supermarket;

/**
 *
 * @author Fathima
 */
class ProductEntry {

    String Productid, Productname, Region;
    int Totalquantity;
    double revenue, Avgperunit;
    Object Revenue;

    public ProductEntry(String Productid, String Productname, String Region, int Totalquantity, double Revenue, double Avgperunit) {
        this.Productid = Productid;
        this.Productname = Productname;
        this.Region = Region;
        this.Totalquantity = Totalquantity;
        this.Revenue = Revenue;
        this.Avgperunit = Avgperunit;
    }


    
}
