package states;

import models.Order;

public class WaitingPhase extends StatusPhase {

	public WaitingPhase(Order order) {
		super(order);
		// TODO Auto-generated constructor stub
	}

	@Override
	public String getPhaseInfo() {
		// TODO Auto-generated method stub
		return "Waiting in Queue";
	}

	@Override
	public void changePhase() {
		// TODO Auto-generated method stub
		order.setStatusPhase(new DiagnosingPhase(order));
	}


}
