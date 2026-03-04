
public class Cartitem {
	private shopping product;
	private int q;
	
	public Cartitem(shopping product, int q) {
		super();
		this.product = product;
		this.q = q;
	}
	public shopping getProduct() {
		return product;
	}
	public void setProduct(shopping product) {
		this.product = product;
	}
	public int getQ() {
		return q;
	}
	public void setQ(int q) {
		this.q = q;
	}
	public int getTotalPrice() {
		return product.getPrice()*q;

	}
	
	

}
