package p007b0;

import android.content.res.TypedArray;
import kotlin.Metadata;
import p123z0.e;

/* JADX INFO: compiled from: TypedArray.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\u001a\u001d\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\b\b\u0001\u0010\u0002\u001a\u00020\u0001H\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u001b\u0010\u0007\u001a\u00020\u0006*\u00020\u00002\b\b\u0001\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Landroid/content/res/TypedArray;", "", "index", "Lza/G;", "a", "(Landroid/content/res/TypedArray;I)V", "", "b", "(Landroid/content/res/TypedArray;I)Ljava/lang/String;", "core-ktx_release"}, k = 2, mv = {1, e.BYTES_FIELD_NUMBER, 0}, xi = 48)
public final class i {
    private static final void a(TypedArray typedArray, int i5) {
        if (!typedArray.hasValue(i5)) {
            throw new IllegalArgumentException("Attribute not defined in set.");
        }
    }

    public static final String b(TypedArray typedArray, int i5) {
        a(typedArray, i5);
        String string = typedArray.getString(i5);
        if (string != null) {
            return string;
        }
        throw new IllegalStateException("Attribute value could not be coerced to String.");
    }
}
