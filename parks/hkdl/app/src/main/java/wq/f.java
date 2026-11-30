package wq;

import com.disney.id.android.core.utilities.SensitiveDataObfuscator;
import java.io.Serializable;
import kotlin.Metadata;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0004\u001a\u0004\b\b\u0010\u0006R\u0019\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\u0004\u001a\u0004\b\n\u0010\u0006R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0004\u001a\u0004\b\f\u0010\u0006R\u0019\u0010\r\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\r\u0010\u0004\u001a\u0004\b\u000e\u0010\u0006R\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lwq/f;", "Ljava/io/Serializable;", "", "text", "Ljava/lang/String;", "e", "()Ljava/lang/String;", "value", "getValue", "singularText", "d", "pluralText", "c", SensitiveDataObfuscator.SharedKeys.CODE, "a", "", "order", "Ljava/lang/Integer;", "b", "()Ljava/lang/Integer;", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class f implements Serializable {
    private final String code;
    private final Integer order;
    private final String pluralText;
    private final String singularText;
    private final String text;
    private final String value;

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getCode() {
        return this.code;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final Integer getOrder() {
        return this.order;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getPluralText() {
        return this.pluralText;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getSingularText() {
        return this.singularText;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final String getText() {
        return this.text;
    }

    public final String getValue() {
        return this.value;
    }
}
