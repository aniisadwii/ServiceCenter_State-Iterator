package states;

import models.Order;

public abstract class StatusPhase {

	protected Order order;
	
	public StatusPhase(Order order) {
		super();
		this.order = order;
	}
	
	public abstract String getPhaseInfo();
	public abstract void changePhase();	
	

}
