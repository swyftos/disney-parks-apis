package androidx.test.internal.runner.filters;

import java.util.regex.Pattern;
import org.junit.runner.Description;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
public final class TestsRegExFilter extends ParentFilter {
    private Pattern pattern = null;

    public void setPattern(String str) {
        this.pattern = Pattern.compile(str);
    }

    @Override // androidx.test.internal.runner.filters.ParentFilter
    protected boolean evaluateTest(Description description) {
        if (this.pattern == null) {
            return true;
        }
        return this.pattern.matcher(String.format("%s#%s", description.getClassName(), description.getMethodName())).find();
    }

    public String describe() {
        return "tests filter";
    }
}
