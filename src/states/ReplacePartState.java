package states;

import models.Order;

public class ReplacePartState extends StatusPhase {

	public ReplacePartState(Order order) {
		super(order);
		// TODO Auto-generated constructor stub
	}

	@Override
	public String getPhaseInfo() {
		// TODO Auto-generated method stub
		return "Replacing Parts";
	}

	@Override
	public void changePhase() {
		// TODO Auto-generated method stub
		order.setStatusPhase(new FinishState(order));

	}

}
