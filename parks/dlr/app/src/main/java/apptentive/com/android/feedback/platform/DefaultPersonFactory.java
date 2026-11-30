package apptentive.com.android.feedback.platform;

import apptentive.com.android.feedback.model.Person;
import fb.a;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0005\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lapptentive/com/android/feedback/platform/DefaultPersonFactory;", "Lfb/a;", "Lapptentive/com/android/feedback/model/Person;", "<init>", "()V", "create", "()Lapptentive/com/android/feedback/model/Person;", "apptentive-feedback_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class DefaultPersonFactory implements a<Person> {
    /* JADX WARN: Can't rename method to resolve collision */
    @Override // fb.a
    @NotNull
    public Person create() {
        return new Person(null, null, null, null, null, 31, null);
    }
}
