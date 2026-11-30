package com.newrelic.agent.android.harvest;

import com.newrelic.agent.android.harvest.type.HarvestableArray;
import com.newrelic.com.google.gson.h;
import com.newrelic.com.google.gson.q;

/* JADX INFO: loaded from: classes4.dex */
public class DataToken extends HarvestableArray {
    private int accountId;
    private int agentId;

    public DataToken() {
        clear();
    }

    public static DataToken newFromJson(h hVar) {
        DataToken dataToken = new DataToken();
        dataToken.setAccountId(hVar.s(0).d());
        dataToken.setAgentId(hVar.s(1).d());
        return dataToken;
    }

    public int[] asIntArray() {
        return new int[]{this.accountId, this.agentId};
    }

    @Override // com.newrelic.agent.android.harvest.type.HarvestableArray, com.newrelic.agent.android.harvest.type.BaseHarvestable, com.newrelic.agent.android.harvest.type.Harvestable
    public h asJsonArray() {
        h hVar = new h();
        hVar.q(new q(Integer.valueOf(this.accountId)));
        hVar.q(new q(Integer.valueOf(this.agentId)));
        return hVar;
    }

    public void clear() {
        this.accountId = 0;
        this.agentId = 0;
    }

    public int getAccountId() {
        return this.accountId;
    }

    public int getAgentId() {
        return this.agentId;
    }

    public boolean isValid() {
        return this.accountId > 0 && this.agentId > 0;
    }

    public void setAccountId(int i) {
        this.accountId = i;
    }

    public void setAgentId(int i) {
        this.agentId = i;
    }

    public String toString() {
        return "DataToken{accountId=" + this.accountId + ", agentId=" + this.agentId + "}";
    }

    public DataToken(int i, int i2) {
        this.accountId = i;
        this.agentId = i2;
    }
}
