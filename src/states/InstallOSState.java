package states;

import models.Order;

public class InstallOSState extends StatusPhase {

	public InstallOSState(Order order) {
		super(order);
		// TODO Auto-generated constructor stub
	}

	@Override
	public String getPhaseInfo() {
		// TODO Auto-generated method stub
		return "Installing OS";
	}

	@Override
	public void changePhase() {
		// TODO Auto-generated method stub
		order.setStatusPhase(new FinishState(order));

	}

}
