package com.disney.wdpro.support.flex;

import com.couchbase.lite.internal.core.C4Constants;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: ColorUI.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0005\b\u0086\b\u0018\u0000 \u00182\u00020\u0001:\u0001\u0018B\u0015\b\u0007\u0012\n\b\u0003\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\r\u0010\u000eR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u000f\u001a\u0004\b\u0010\u0010\u0007R\u0014\u0010\u0012\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u001c\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0016\u0010\u0017\u001a\u0004\u0018\u00010\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u000f¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/support/flex/ColorUI;", "", "", "_string", "<init>", "(Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "get_string", "Lkotlin/text/Regex;", "hexRegex", "Lkotlin/text/Regex;", "", "colorStringArray", "Ljava/util/List;", "colorString", "Companion", "disney-support-lib_release"}, k = 1, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@SourceDebugExtension({"SMAP\nColorUI.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ColorUI.kt\ncom/disney/wdpro/support/flex/ColorUI\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,81:1\n766#2:82\n857#2,2:83\n1549#2:86\n1620#2,3:87\n1#3:85\n*S KotlinDebug\n*F\n+ 1 ColorUI.kt\ncom/disney/wdpro/support/flex/ColorUI\n*L\n30#1:82\n30#1:83,2\n64#1:86\n64#1:87,3\n*E\n"})
public final /* data */ class ColorUI {
    private final String _string;
    private final String colorString;
    private final List<String> colorStringArray;
    private final Regex hexRegex;

    /* JADX WARN: Illegal instructions before constructor call */
    @JsonCreator
    public ColorUI() {
        String str = null;
        this(str, 1, str);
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
        return "ColorUI(_string=" + this._string + ")";
    }

    /* JADX WARN: Code duplicated, block: B:15:0x004d  */
    @JsonCreator
    public ColorUI(@JsonProperty("_string") String str) {
        ArrayList arrayList;
        List listSplit$default;
        this._string = str;
        this.hexRegex = new Regex("([A-Fa-f0-9]{6,8})");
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
        this((i & 1) != 0 ? "ffffff" : str);
    }
}
