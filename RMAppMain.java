package javaAssign;  
  
  
	import 	java.time.LocalDate; 
import java.util.List;  
public class Order { private String orderId; private String buyer; private List<String> 
	items; 	private 	double 
totalAmount;  
private LocalDate purchaseDate;  
  
  
public Order(String orderId, String buyer, List<String> items, double totalAmount, 
LocalDate purchaseDate) {  
this.orderId = orderId; this.buyer = 
buyer; 	this.items 	= 	items; this.totalAmount = totalAmount; this.purchaseDate = purchaseDate;  
}  
  
public String getOrderId() { return orderId; } public String getBuyer() { return buyer; } public List<String> getItems() { return items; } public double getTotalAmount() { return totalAmount; } public LocalDate getPurchaseDate() { return purchaseDate; }  
 public void setTotalAmount(double amt) { this.totalAmount = amt; }  
  
  
public void printOrder() {  
System.out.println("OrderID: " + orderId + ", Buyer: " + buyer + ", Amount: " +  
totalAmount);  
}  
}  
#ReturnRequest.java  
package javaAssign;  
  
  
public class ReturnRequest { private 	String 	rmaId; private 	String 	orderId; private 	String 	reason; 
private String condition;  
private String status  public ReturnRequest(String rmaId, String orderId, String reason, String condition) { this.rmaId = rmaId; this.orderId = orderId; this.reason = reason; this.condition = condition; this.status = "REQUESTED";  
}  
public String getRmaId() { return rmaId; } public String getOrderId() { return orderId; } public String getReason() { return reason; } public 
String getCondition() { return condition; } public String getStatus() { return status; } private void setStatus(String newStatus) { this.status = newStatus; }  
  
  
public void approve() { if (status.equals("REQUESTED")) { setStatus("APPROVED");  
}  
}  
  
  
	public 	void 	deny() 	{ 	if 
(status.equals("REQUESTED")) 	{ setStatus("DENIED");  
}  
}  
  
  
public void markRefunded() { if (status.equals("APPROVED")) { setStatus("REFUNDED");  
}  
}  
  
  
public void printRequest() {  
System.out.println("RMA: " + rmaId + ", Order: " + orderId + ", Status: " + status + ", Reason: " + reason);  
}  
}  
  
  
#Refund.java package javaAssign; import java.time.LocalDate;  
  
  
	public 	class 	Refund 	{ 
protected String refundId; protected String rmaId; protected String method; protected double amount;  protected LocalDate processedDate;  
  
  
public Refund(String refundId, String rmaId, String method, double amount) { this.refundId = refundId; this.rmaId = rmaId; this.method = method; this.amount = amount;  
}  
  
public String getRefundId() { return refundId; } public String getRmaId() { return rmaId; } public String getMethod() { return method; } public double getAmount() { return amount; }  
  
public void processRefund() { this.processedDate 
= LocalDate.now();  
System.out.println("Refund processed: " + refundId + ", Method: " + method + ", Amount: " + amount);  
}  
}  
#CardRefund.java  
package javaAssign;  
  
  
public class CardRefund extends Refund { private 
String cardNumber;  
  
public 	CardRefund(String refundId, String 	rmaId, double 	amount, 	String cardNumber) {  
super(refundId, rmaId, "CARD", amount); this.cardNumber 
= cardNumber;  
}  
  
  
@Override public void processRefund() { this.processedDate = java.time.LocalDate.now();  
System.out.println("Card refund processed to card " + cardNumber + " | Amount: " + amount);  
}  
}  
#WalletRefund.java  
package javaAssign;  
  
  
public class WalletRefund extends Refund { private 
String walletId;  
  
public WalletRefund(String refundId, String rmaId, double amount, String walletId)  
{  
super(refundId, rmaId, "WALLET", amount);  this.walletId = walletId;  
}  
  
  
@Override public void processRefund() { this.processedDate = java.time.LocalDate.now();  
System.out.println("Wallet refund credited to wallet " + walletId + " | Amount: " + amount);  
}  
}  
#RMAService.java  package javaAssign; import java.util.*; public class RMAService { private List<Order> orders = new ArrayList<>(); private List<ReturnRequest> requests = new ArrayList<>(); private 
List<Refund> refunds = new ArrayList<>();  public void addOrder(Order order) { orders.add(order);  
}  
  
public ReturnRequest createRMA(String orderId, String reason) { return createRMA(orderId, reason, "GOOD", new ArrayList<>());  
}  
  
  
public ReturnRequest createRMA(String orderId, String reason, String condition,  
List<String> photos) {  
String rmaId = "RMA" + (requests.size() + 1);  
ReturnRequest req = new ReturnRequest(rmaId, orderId, reason, condition); requests.add(req);  
System.out.println("Created RMA: " + rmaId); return req;  
}  
	public 	void 	inspectItem(ReturnRequest 	req, 	String 	condition) 	{ 
System.out.println("Inspecting item for RMA: " + req.getRmaId());  
if (condition.equalsIgnoreCase("GOOD") ||  
condition.equalsIgnoreCase("DAMAGED")) {  
req.approve();  
System.out.println("RMA Approved.");  
} else { req.deny();  
System.out.println("RMA Denied.");  
}  
}  
public void processRefund(ReturnRequest req, double amount, String type) { if 
(!req.getStatus().equals("APPROVED")) {  
System.out.println("Refund cannot be processed. Status: " + req.getStatus()); return;  
}  
  
  
	Refund 	refund; 	if 
(type.equalsIgnoreCase("CARD")) {  
refund = new CardRefund("RF" + (refunds.size() + 1), req.getRmaId(), amount,  "****1234");  
} else {  
refund = new WalletRefund("RF" + (refunds.size() + 1), req.getRmaId(),  
amount, "WLT9876");  
}  
  
  
refund.processRefund(); refunds.add(refund); req.markRefunded();  
}  
  
public void printSummary() {  
System.out.println("\n--- Daily Summary ---");  
System.out.println("Total Orders: " + orders.size());  
System.out.println("Total RMA Requests: " + requests.size());  
System.out.println("Total Refunds: " + refunds.size());  
}  
}  
#RMAppMain.java  
package 	javaAssign; 	import 
java.time.LocalDate; import java.util.Arrays;  public class RMAppMain { public static void main(String[] args) {  
RMAService service = new RMAService();  
service.addOrder(new Order("O1", "Alice", Arrays.asList("Laptop",  
"Mouse"), 50000, LocalDate.now()));  
service.addOrder(new Order("O2", "Bob", Arrays.asList("Phone"), 20000,  
LocalDate.now()));  
ReturnRequest r1 = service.createRMA("O1", "Not satisfied");  
ReturnRequest r2 = service.createRMA("O2", "Screen cracked",  "DAMAGED", Arrays.asList("photo1.jpg"));  
  
  
service.inspectItem(r1, "GOOD"); service.inspectItem(r2, "DAMAGED"); service.processRefund(r1, 50000, "CARD"); service.processRefund(r2, 20000, "WALLET"); service.printSummary();  
}  
}  
