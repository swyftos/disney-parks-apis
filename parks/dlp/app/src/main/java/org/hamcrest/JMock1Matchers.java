package org.hamcrest;

import org.hamcrest.core.IsEqual;
import org.hamcrest.integration.JMock1Adapter;
import org.jmock.core.Constraint;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dlp-dex\classes6.dex */
public class JMock1Matchers {
    public static Constraint equalTo(String str) {
        return JMock1Adapter.adapt(IsEqual.equalTo(str));
    }
}
