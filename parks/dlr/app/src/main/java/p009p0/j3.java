package p009p0;

import android.R;
import android.content.res.Resources;
import e3.h;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p008n1.m;
import p008n1.w;
import s0.e;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'Cut' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:485)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByField(EnumVisitor.java:399)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByWrappedInsn(EnumVisitor.java:364)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:349)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:284)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInvoke(EnumVisitor.java:315)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:288)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:160)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\b\u0080\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B!\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\u000e\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0013\u001a\u0004\b\u0016\u0010\u0015j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001b¨\u0006\u001c"}, d2 = {"Lp0/j3;", "", "", "key", "", "stringId", "drawableId", "<init>", "(Ljava/lang/String;ILjava/lang/Object;II)V", "", "resolvedString", "(Ln1/m;I)Ljava/lang/String;", "Landroid/content/res/Resources;", "resources", "resolveString", "(Landroid/content/res/Resources;)Ljava/lang/String;", "Ljava/lang/Object;", "getKey", "()Ljava/lang/Object;", "I", "getStringId", "()I", "getDrawableId", "Cut", "Copy", "Paste", "SelectAll", "Autofill", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class j3 {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ j3[] $VALUES;
    public static final j3 Autofill;
    public static final j3 Copy;
    public static final j3 Cut;
    public static final j3 Paste;
    public static final j3 SelectAll;
    private final int drawableId;

    @NotNull
    private final Object key;
    private final int stringId;

    private static final /* synthetic */ j3[] $values() {
        return new j3[]{Cut, Copy, Paste, SelectAll, Autofill};
    }

    static {
        e eVar = e.f21635a;
        Cut = new j3("Cut", 0, eVar.c(), R.string.cut, R.attr.actionModeCutDrawable);
        Copy = new j3("Copy", 1, eVar.b(), R.string.copy, R.attr.actionModeCopyDrawable);
        Paste = new j3("Paste", 2, eVar.d(), R.string.paste, R.attr.actionModePasteDrawable);
        SelectAll = new j3("SelectAll", 3, eVar.e(), R.string.selectAll, R.attr.actionModeSelectAllDrawable);
        Autofill = new j3("Autofill", 4, eVar.a(), R.string.autofill, 0);
        j3[] j3VarArr$values = $values();
        $VALUES = j3VarArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(j3VarArr$values);
    }

    private j3(String str, int i6, Object obj, int i7, int i8) {
        super(str, i6);
        this.key = obj;
        this.stringId = i7;
        this.drawableId = i8;
    }

    @NotNull
    public static EnumEntries<j3> getEntries() {
        return $ENTRIES;
    }

    public static j3 valueOf(String str) {
        return (j3) Enum.valueOf(j3.class, str);
    }

    public static j3[] values() {
        return (j3[]) $VALUES.clone();
    }

    public final int getDrawableId() {
        return this.drawableId;
    }

    @NotNull
    public final Object getKey() {
        return this.key;
    }

    public final int getStringId() {
        return this.stringId;
    }

    @NotNull
    public final String resolveString(@NotNull Resources resources) {
        return resources.getString(this.stringId);
    }

    @NotNull
    public final String resolvedString(@Nullable m mVar, int i6) {
        if (w.P()) {
            w.Y(-309609081, i6, -1, "androidx.compose.foundation.text.TextContextMenuItems.resolvedString (ContextMenu.android.kt:188)");
        }
        String strA = h.a(this.stringId, mVar, 0);
        if (w.P()) {
            w.X();
        }
        return strA;
    }
}
