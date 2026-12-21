package androidx.test.espresso.matcher;

import androidx.test.espresso.core.internal.deps.guava.base.Preconditions;
import org.hamcrest.BaseMatcher;
import org.hamcrest.Description;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
public abstract class BoundedMatcher<T, S extends T> extends BaseMatcher<T> {
    private final Class expectedType;
    private final Class[] interfaceTypes;

    public BoundedMatcher(Class<? extends S> cls) {
        this.expectedType = (Class) Preconditions.checkNotNull(cls);
        this.interfaceTypes = new Class[0];
    }

    public void describeMismatch(Object obj, Description description) {
        if (obj == null) {
            description.appendText("item was null");
            return;
        }
        if (!this.expectedType.isInstance(obj)) {
            description.appendText("item does not extend ").appendText(this.expectedType.getName());
            return;
        }
        for (Class cls : this.interfaceTypes) {
            if (!cls.isInstance(obj)) {
                description.appendText("item does not implement ").appendText(cls.getName());
                return;
            }
        }
    }

    protected abstract boolean matchesSafely(S s);

    public final boolean matches(Object obj) {
        if (obj == null || !this.expectedType.isInstance(obj)) {
            return false;
        }
        for (Class cls : this.interfaceTypes) {
            if (!cls.isInstance(obj)) {
                return false;
            }
        }
        return matchesSafely(obj);
    }

    public BoundedMatcher(Class<?> cls, Class<?> cls2, Class<?>... clsArr) {
        this.expectedType = (Class) Preconditions.checkNotNull(cls);
        Preconditions.checkNotNull(clsArr);
        Class[] clsArr2 = new Class[clsArr.length + 1];
        this.interfaceTypes = clsArr2;
        clsArr2[0] = (Class) Preconditions.checkNotNull(cls2);
        Preconditions.checkArgument(cls2.isInterface());
        int i = 1;
        for (Class<?> cls3 : clsArr) {
            this.interfaceTypes[i] = (Class) Preconditions.checkNotNull(cls3);
            Preconditions.checkArgument(cls3.isInterface());
            i++;
        }
    }
}
