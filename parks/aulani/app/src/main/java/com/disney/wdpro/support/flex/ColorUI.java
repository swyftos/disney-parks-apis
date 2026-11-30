package com.disney.wdpro.support.flex;

import android.content.Context;
import androidx.core.content.ContextCompat;
import com.disney.wdpro.support.R;
import com.disney.wdpro.support.util.ViewUtil;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: ColorUI.kt */
/* JADX INFO: loaded from: aulani-dex\classes5.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0004\b\u0086\b\u0018\u0000 \u001a2\u00020\u0001:\u0001\u001aB\u0011\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0004J\u0014\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003J\u001a\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00072\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÂ\u0003J\u0015\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\u0018\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\b\b\u0003\u0010\u000b\u001a\u00020\u0013J\u0018\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0014\u001a\u00020\u00152\b\b\u0003\u0010\u000b\u001a\u00020\u0013J\t\u0010\u0018\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0003HÖ\u0001R\u0010\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001b"}, d2 = {"Lcom/disney/wdpro/support/flex/ColorUI;", "", "_string", "", "(Ljava/lang/String;)V", "colorString", "colorStringArray", "", "hexRegex", "Lkotlin/text/Regex;", TtmlNode.ATTR_TTS_COLOR, "defaultColor", "colorList", "component1", "copy", "equals", "", "other", "getColor", "", "context", "Landroid/content/Context;", "getColorArray", "", "hashCode", "toString", "Companion", "disney-support-lib_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class ColorUI {
    private static final String DELIMITER = ",";
    private static final String HEX_PATTERN = "([A-Fa-f0-9]{6,8})";
    private static final String WHITE_HEX = "ffffff";
    private final String _string;
    private final String colorString;
    private final List<String> colorStringArray;
    private final Regex hexRegex;

    /* JADX WARN: Illegal instructions before constructor call */
    public ColorUI() {
        String str = null;
        this(str, 1, str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    private final String get_string() {
        return this._string;
    }

    public static /* synthetic */ ColorUI copy$default(ColorUI colorUI, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = colorUI._string;
        }
        return colorUI.copy(str);
    }

    public final ColorUI copy(String _string) {
        return new ColorUI(_string);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof ColorUI) && Intrinsics.areEqual(this._string, ((ColorUI) other)._string);
    }

    public int hashCode() {
        String str = this._string;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    public String toString() {
        return "ColorUI(_string=" + this._string + ')';
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0057  */
    public ColorUI(String str) {
        ArrayList arrayList;
        List listSplit$default;
        this._string = str;
        this.hexRegex = new Regex(HEX_PATTERN);
        if (str != null && (listSplit$default = StringsKt.split$default(str, new String[]{DELIMITER}, false, 0, 6, (Object) null)) != null) {
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : listSplit$default) {
                if (this.hexRegex.matches((String) obj)) {
                    arrayList2.add(obj);
                }
            }
            arrayList = arrayList2;
            arrayList = arrayList.isEmpty() ? null : arrayList;
        }
        this.colorStringArray = arrayList;
        this.colorString = arrayList != null ? (String) CollectionsKt.firstOrNull(arrayList) : null;
    }

    public /* synthetic */ ColorUI(String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? WHITE_HEX : str);
    }

    public static /* synthetic */ String color$default(ColorUI colorUI, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = null;
        }
        return colorUI.color(str);
    }

    public final String color(String defaultColor) {
        String str = this.colorString;
        if (str == null) {
            str = null;
            if (defaultColor != null && this.hexRegex.matches(defaultColor)) {
                return defaultColor;
            }
        }
        return str;
    }

    public static /* synthetic */ List colorList$default(ColorUI colorUI, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = null;
        }
        return colorUI.colorList(str);
    }

    public final List<String> colorList(String defaultColor) {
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

    public static /* synthetic */ int getColor$default(ColorUI colorUI, Context context, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = R.color.white;
        }
        return colorUI.getColor(context, i);
    }

    public final int getColor(Context context, int defaultColor) {
        Intrinsics.checkNotNullParameter(context, "context");
        return ViewUtil.computeEffectiveColor(context, this.colorString, defaultColor);
    }

    public static /* synthetic */ int[] getColorArray$default(ColorUI colorUI, Context context, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = R.color.white;
        }
        return colorUI.getColorArray(context, i);
    }

    public final int[] getColorArray(Context context, int defaultColor) {
        ArrayList arrayList;
        Intrinsics.checkNotNullParameter(context, "context");
        List<String> list = this.colorStringArray;
        if (list != null) {
            List<String> list2 = list;
            ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
            Iterator<T> it = list2.iterator();
            while (it.hasNext()) {
                arrayList2.add(Integer.valueOf(ViewUtil.computeEffectiveColor(context, (String) it.next(), defaultColor)));
            }
            arrayList = arrayList2;
        } else {
            arrayList = null;
        }
        int size = arrayList != null ? arrayList.size() : 0;
        if (size <= 0 || arrayList == null) {
            int color = ContextCompat.getColor(context, defaultColor);
            return new int[]{color, color};
        }
        if (size == 1) {
            int iIntValue = ((Number) CollectionsKt.first(arrayList)).intValue();
            return new int[]{iIntValue, iIntValue};
        }
        return CollectionsKt.toIntArray(arrayList);
    }
}
