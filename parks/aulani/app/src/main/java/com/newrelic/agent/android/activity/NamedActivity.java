package com.newrelic.agent.android.activity;

/* JADX INFO: loaded from: aulani-dex\classes3.dex */
public class NamedActivity extends BaseMeasuredActivity {
    public NamedActivity(String str) {
        setName(str);
        setAutoInstrumented(false);
    }

    public void rename(String str) {
        setName(str);
    }
}
