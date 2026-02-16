package com.dispatch.dispatchsystem.dto;

import java.util.List;

public class DispatchWrapperResponse {

    private List<DispatchPlanResponse> dispatchPlan;

    public DispatchWrapperResponse(List<DispatchPlanResponse> dispatchPlan) {
        this.dispatchPlan = dispatchPlan;
    }

    public List<DispatchPlanResponse> getDispatchPlan() {
        return dispatchPlan;
    }
}
