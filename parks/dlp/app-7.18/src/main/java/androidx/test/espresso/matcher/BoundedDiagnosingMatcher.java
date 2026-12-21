package androidx.test.espresso.matcher;

import androidx.test.espresso.core.internal.deps.guava.base.Preconditions;
import java.util.ArrayList;
import org.hamcrest.BaseMatcher;
import org.hamcrest.Description;
import org.hamcrest.Matcher;
import org.hamcrest.Matchers;
import org.hamcrest.StringDescription;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
public abstract class BoundedDiagnosingMatcher<S, T extends S> extends BaseMatcher<S> {
    private final Matcher matcher;

    public BoundedDiagnosingMatcher(Class<? extends S> cls) {
        this.matcher = Matchers.instanceOf((Class) Preconditions.checkNotNull(cls));
    }

    public final void describeMismatch(Object obj, Description description) {
        if (obj == null) {
            description.appendText("was null");
        } else if (this.matcher.matches(obj)) {
            matchesSafely(obj, description);
        } else {
            this.matcher.describeMismatch(obj, description);
        }
    }

    protected abstract void describeMoreTo(Description description);

    public final void describeTo(Description description) {
        this.matcher.describeTo(description);
        StringDescription stringDescription = new StringDescription();
        describeMoreTo(stringDescription);
        String string = stringDescription.toString();
        if (string.isEmpty()) {
            return;
        }
        description.appendText(" and ").appendText(string);
    }

    public final boolean matches(Object obj) {
        return obj != null && this.matcher.matches(obj) && matchesSafely(obj, Description.NONE);
    }

    protected abstract boolean matchesSafely(T t, Description description);

    public BoundedDiagnosingMatcher(Class<? extends S> cls, Class<?> cls2, Class<?>... clsArr) {
        ArrayList arrayList = new ArrayList(clsArr.length + 2);
        arrayList.add(Matchers.instanceOf((Class) Preconditions.checkNotNull(cls)));
        Preconditions.checkNotNull(clsArr);
        arrayList.add(Matchers.instanceOf((Class) Preconditions.checkNotNull(cls2)));
        Preconditions.checkArgument(cls2.isInterface());
        for (Class<?> cls3 : clsArr) {
            arrayList.add(Matchers.instanceOf((Class) Preconditions.checkNotNull(cls3)));
            Preconditions.checkArgument(cls3.isInterface());
        }
        this.matcher = Matchers.allOf(arrayList);
    }
}
