package com.disney.wdpro.support.flex;

import android.content.Context;
import androidx.core.content.a;
import com.disney.wdpro.facility.flex.e0;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import h70.c;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0087\b\u0018\u0000 \u001d2\u00020\u0001:\u0001\u001dB\u0015\b\u0007\u0012\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0014\u0010\r\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0003J\u001a\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u000b2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0003J\u0018\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\b\b\u0003\u0010\u000e\u001a\u00020\u0011J\u0018\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0012\u001a\u00020\u00132\b\b\u0003\u0010\u000e\u001a\u00020\u0011J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\u0017\u001a\u00020\u00002\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\u0011HÖ\u0001J\t\u0010\u001c\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001e"}, d2 = {"Lcom/disney/wdpro/support/flex/ColorUI;", "", "_string", "", "<init>", "(Ljava/lang/String;)V", "get_string", "()Ljava/lang/String;", "hexRegex", "Lkotlin/text/Regex;", "colorStringArray", "", "colorString", "color", "defaultColor", "colorList", "getColor", "", "context", "Landroid/content/Context;", "getColorArray", "", "component1", "copy", "equals", "", "other", "hashCode", "toString", "Companion", "disney-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nColorUI.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ColorUI.kt\ncom/disney/wdpro/support/flex/ColorUI\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,81:1\n774#2:82\n865#2,2:83\n1563#2:86\n1634#2,3:87\n1#3:85\n*S KotlinDebug\n*F\n+ 1 ColorUI.kt\ncom/disney/wdpro/support/flex/ColorUI\n*L\n30#1:82\n30#1:83,2\n64#1:86\n64#1:87,3\n*E\n"})
public final /* data */ class ColorUI {

    @NotNull
    private static final String DELIMITER = ",";

    @NotNull
    private static final String HEX_PATTERN = "([A-Fa-f0-9]{6,8})";

    @NotNull
    private static final String WHITE_HEX = "ffffff";

    @Nullable
    private final String _string;

    @Nullable
    private final String colorString;

    @Nullable
    private final List<String> colorStringArray;

    @NotNull
    private final Regex hexRegex;
    public static final int $stable = 8;

    /* JADX WARN: Illegal instructions before constructor call */
    @JsonCreator
    public ColorUI() {
        String str = null;
        this(str, 1, str);
    }

    public static /* synthetic */ String color$default(ColorUI colorUI, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = null;
        }
        return colorUI.color(str);
    }

    public static /* synthetic */ List colorList$default(ColorUI colorUI, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = null;
        }
        return colorUI.colorList(str);
    }

    public static /* synthetic */ ColorUI copy$default(ColorUI colorUI, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = colorUI._string;
        }
        return colorUI.copy(str);
    }

    public static /* synthetic */ int getColor$default(ColorUI colorUI, Context context, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = c.white;
        }
        return colorUI.getColor(context, i);
    }

    public static /* synthetic */ int[] getColorArray$default(ColorUI colorUI, Context context, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = c.white;
        }
        return colorUI.getColorArray(context, i);
    }

    @Nullable
    public final String color(@Nullable String defaultColor) {
        String str = this.colorString;
        if (str == null) {
            str = null;
            if (defaultColor != null && this.hexRegex.matches(defaultColor)) {
                return defaultColor;
            }
        }
        return str;
    }

    @Nullable
    public final List<String> colorList(@Nullable String defaultColor) {
        List<String> list = this.colorStringArray;
        if (list == null) {
            list = null;
            if (defaultColor != null) {
                if (!this.hexRegex.matches(defaultColor)) {
                    defaultColor = null;
                }
                if (defaultColor != null) {
                    return CollectionsKt.listOf(new String[]{defaultColor, defaultColor});
                }
            }
        }
        return list;
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String get_string() {
        return this._string;
    }

    @NotNull
    public final ColorUI copy(@JsonProperty("_string") @Nullable String _string) {
        return new ColorUI(_string);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof ColorUI) && Intrinsics.areEqual(this._string, ((ColorUI) other)._string);
    }

    public final int getColor(@NotNull Context context, int defaultColor) {
        Intrinsics.checkNotNullParameter(context, "context");
        return e0.b(context, this.colorString, defaultColor);
    }

    @NotNull
    public final int[] getColorArray(@NotNull Context context, int defaultColor) {
        ArrayList arrayList;
        Intrinsics.checkNotNullParameter(context, "context");
        List<String> list = this.colorStringArray;
        if (list != null) {
            List<String> list2 = list;
            arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
            Iterator<T> it = list2.iterator();
            while (it.hasNext()) {
                arrayList.add(Integer.valueOf(e0.b(context, (String) it.next(), defaultColor)));
            }
        } else {
            arrayList = null;
        }
        int size = arrayList != null ? arrayList.size() : 0;
        if (size <= 0 || arrayList == null) {
            int color = a.getColor(context, defaultColor);
            return new int[]{color, color};
        }
        if (size != 1) {
            return CollectionsKt.toIntArray(arrayList);
        }
        int iIntValue = ((Number) CollectionsKt.first(arrayList)).intValue();
        return new int[]{iIntValue, iIntValue};
    }

    @Nullable
    public final String get_string() {
        return this._string;
    }

    public int hashCode() {
        String str = this._string;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    @NotNull
    public String toString() {
        return "ColorUI(_string=" + this._string + ")";
    }

    /* JADX WARN: Code duplicated, block: B:15:0x004d  */
    @JsonCreator
    public ColorUI(@JsonProperty("_string") @Nullable String str) {
        ArrayList arrayList;
        List listSplit$default;
        this._string = str;
        this.hexRegex = new Regex(HEX_PATTERN);
        if (str != null && (listSplit$default = StringsKt.split$default(str, new String[]{","}, false, 0, 6, (Object) null)) != null) {
            arrayList = new ArrayList();
            for (Object obj : listSplit$default) {
                if (this.hexRegex.matches((String) obj)) {
                    arrayList.add(obj);
                }
            }
            arrayList = arrayList.isEmpty() ? null : arrayList;
        }
        this.colorStringArray = arrayList;
        this.colorString = arrayList != null ? (String) CollectionsKt.firstOrNull(arrayList) : null;
    }

    public /* synthetic */ ColorUI(String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? WHITE_HEX : str);
    }
}
