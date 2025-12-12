package states;

import models.Order;

public class DiagnosingPhase extends StatusPhase {


	public DiagnosingPhase(Order order) {
		super(order);
		// TODO Auto-generated constructor stub
	}

	@Override
	public String getPhaseInfo() {
		// TODO Auto-generated method stub
		return "Diagnosing";
	}

	@Override
	public void changePhase() {
		// TODO Auto-generated method stub
		if(order.getDamage().equals("Software")) {
			order.setStatusPhase(new InstallOSState(order));
		} else {
			order.setStatusPhase(new ReplacePartState(order));
		}
	}

}
