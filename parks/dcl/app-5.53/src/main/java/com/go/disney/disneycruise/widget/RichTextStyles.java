package com.go.disney.disneycruise.widget;

import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: RichTextStyles.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001BO\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u0019\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00020\u000e¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0017\u001a\u0004\b\u001a\u0010\u0019R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0017\u001a\u0004\b\u001b\u0010\u0019R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0017\u001a\u0004\b\u001c\u0010\u0019R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0017\u001a\u0004\b\u001d\u0010\u0019R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\u0017\u001a\u0004\b\u001e\u0010\u0019¨\u0006\u001f"}, d2 = {"Lcom/go/disney/disneycruise/widget/RichTextStyles;", "", "", "paragraphStyle", "boldStyle", "italicStyle", "orderedListStyle", "unorderedListStyle", "hyperLinkStyle", "<init>", "(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;)V", "", "toString", "()Ljava/lang/String;", "", "toMap", "()Ljava/util/Map;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/Integer;", "getParagraphStyle", "()Ljava/lang/Integer;", "getBoldStyle", "getItalicStyle", "getOrderedListStyle", "getUnorderedListStyle", "getHyperLinkStyle", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
@SourceDebugExtension({"SMAP\nRichTextStyles.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RichTextStyles.kt\ncom/go/disney/disneycruise/widget/RichTextStyles\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,32:1\n1#2:33\n*E\n"})
public final /* data */ class RichTextStyles {
    private final Integer boldStyle;
    private final Integer hyperLinkStyle;
    private final Integer italicStyle;
    private final Integer orderedListStyle;
    private final Integer paragraphStyle;
    private final Integer unorderedListStyle;

    public RichTextStyles() {
        this(null, null, null, null, null, null, 63, null);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RichTextStyles)) {
            return false;
        }
        RichTextStyles richTextStyles = (RichTextStyles) other;
        return Intrinsics.areEqual(this.paragraphStyle, richTextStyles.paragraphStyle) && Intrinsics.areEqual(this.boldStyle, richTextStyles.boldStyle) && Intrinsics.areEqual(this.italicStyle, richTextStyles.italicStyle) && Intrinsics.areEqual(this.orderedListStyle, richTextStyles.orderedListStyle) && Intrinsics.areEqual(this.unorderedListStyle, richTextStyles.unorderedListStyle) && Intrinsics.areEqual(this.hyperLinkStyle, richTextStyles.hyperLinkStyle);
    }

    public int hashCode() {
        Integer num = this.paragraphStyle;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.boldStyle;
        int iHashCode2 = (iHashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.italicStyle;
        int iHashCode3 = (iHashCode2 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Integer num4 = this.orderedListStyle;
        int iHashCode4 = (iHashCode3 + (num4 == null ? 0 : num4.hashCode())) * 31;
        Integer num5 = this.unorderedListStyle;
        int iHashCode5 = (iHashCode4 + (num5 == null ? 0 : num5.hashCode())) * 31;
        Integer num6 = this.hyperLinkStyle;
        return iHashCode5 + (num6 != null ? num6.hashCode() : 0);
    }

    public RichTextStyles(Integer num, Integer num2, Integer num3, Integer num4, Integer num5, Integer num6) {
        this.paragraphStyle = num;
        this.boldStyle = num2;
        this.italicStyle = num3;
        this.orderedListStyle = num4;
        this.unorderedListStyle = num5;
        this.hyperLinkStyle = num6;
    }

    public /* synthetic */ RichTextStyles(Integer num, Integer num2, Integer num3, Integer num4, Integer num5, Integer num6, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : num, (i & 2) != 0 ? null : num2, (i & 4) != 0 ? null : num3, (i & 8) != 0 ? null : num4, (i & 16) != 0 ? null : num5, (i & 32) != 0 ? null : num6);
    }

    public final Integer getHyperLinkStyle() {
        return this.hyperLinkStyle;
    }

    public String toString() {
        return toMap().toString();
    }

    public final Map<String, Integer> toMap() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Integer num = this.paragraphStyle;
        if (num != null) {
        }
        Integer num2 = this.boldStyle;
        if (num2 != null) {
        }
        Integer num3 = this.italicStyle;
        if (num3 != null) {
        }
        Integer num4 = this.orderedListStyle;
        if (num4 != null) {
        }
        Integer num5 = this.unorderedListStyle;
        if (num5 != null) {
        }
        return linkedHashMap;
    }
}
