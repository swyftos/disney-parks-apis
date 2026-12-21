package androidx.test.internal.events.client;

import android.util.Log;
import androidx.annotation.NonNull;
import androidx.test.internal.util.Checks;
import androidx.test.services.events.ParcelableConverter;
import androidx.test.services.events.TestEventException;
import androidx.test.services.events.discovery.TestDiscoveryFinishedEvent;
import androidx.test.services.events.discovery.TestDiscoveryStartedEvent;
import androidx.test.services.events.discovery.TestFoundEvent;
import java.util.Iterator;
import org.junit.runner.Description;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
public final class TestDiscovery {
    private final TestDiscoveryEventService testDiscoveryEventService;

    public TestDiscovery(@NonNull TestDiscoveryEventService testDiscoveryEventService) {
        this.testDiscoveryEventService = (TestDiscoveryEventService) Checks.checkNotNull(testDiscoveryEventService, "testDiscoveryEventService can't be null");
    }

    public void addTests(@NonNull Description description) throws TestEventClientException {
        Checks.checkNotNull(description, "description cannot be null");
        this.testDiscoveryEventService.send(new TestDiscoveryStartedEvent());
        addTest(description);
        this.testDiscoveryEventService.send(new TestDiscoveryFinishedEvent());
    }

    private void addTest(Description description) {
        if (description.isEmpty()) {
            Log.d("TestDiscovery", "addTest called with an empty test description");
            return;
        }
        if (description.isTest()) {
            if (!JUnitValidator.validateDescription(description)) {
                String className = description.getClassName();
                String methodName = description.getMethodName();
                StringBuilder sb = new StringBuilder(String.valueOf(className).length() + 38 + String.valueOf(methodName).length());
                sb.append("JUnit reported ");
                sb.append(className);
                sb.append("#");
                sb.append(methodName);
                sb.append("; discarding as bogus.");
                Log.w("TestDiscovery", sb.toString());
                return;
            }
            try {
                this.testDiscoveryEventService.send(new TestFoundEvent(ParcelableConverter.getTestCaseFromDescription(description)));
                return;
            } catch (TestEventException e) {
                Log.e("TestDiscovery", "Failed to get test description", e);
                return;
            }
        }
        Iterator it = description.getChildren().iterator();
        while (it.hasNext()) {
            addTest((Description) it.next());
        }
    }
}
