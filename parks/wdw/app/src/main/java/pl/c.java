package pl;

import com.disney.wdpro.android.mdx.business.m;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes32.dex */
public class c extends m {
    private Pattern regexPattern;

    public c(String str, int i) {
        super(i);
        this.regexPattern = Pattern.compile(str);
    }

    @Override // com.disney.wdpro.android.mdx.business.m
    public boolean f(CharSequence charSequence) {
        return this.regexPattern.matcher(charSequence).matches();
    }
}
