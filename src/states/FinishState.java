package states;

import models.Order;

public class FinishState extends StatusPhase {

	public FinishState(Order order) {
		super(order);
		// TODO Auto-generated constructor stub
	}

	@Override
	public String getPhaseInfo() {
		// TODO Auto-generated method stub
		return "Ready to Pickup";
	}

	@Override
	public void changePhase() {
		// TODO Auto-generated method stub

	}

}
