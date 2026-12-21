package androidx.test.internal.events.client;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import org.junit.runner.Description;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
abstract class JUnitDescriptionParser {
    public static List getAllTestCaseDescriptions(Description description) {
        ArrayList arrayList = new ArrayList();
        ArrayDeque arrayDeque = new ArrayDeque();
        arrayDeque.add(description);
        while (!arrayDeque.isEmpty()) {
            Description description2 = (Description) arrayDeque.pop();
            arrayDeque.addAll(description2.getChildren());
            if (description2.isTest()) {
                arrayList.add(description2);
            }
        }
        return arrayList;
    }
}
