package Order;

public class DespenseState implements OrderState {

    @Override
    public boolean next(OrderContext order) {
        System.out.println("Please Collect the items from the tray.!!!");
        return true;
    }

    @Override
    public void cancel(OrderContext order) {
        return;
    }

    @Override
    public String getStatus() {
        return "Thanks do come again.!!";
    }
}
