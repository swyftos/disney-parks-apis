package org.junit.runners;

import org.junit.runners.model.InitializationError;
import org.junit.runners.model.TestClass;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dlp-dex\classes5.dex */
public final class JUnit4 extends BlockJUnit4ClassRunner {
    public JUnit4(Class<?> cls) throws InitializationError {
        super(new TestClass(cls));
    }
}
