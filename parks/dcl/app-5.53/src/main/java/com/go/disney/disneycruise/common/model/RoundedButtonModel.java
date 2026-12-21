package com.go.disney.disneycruise.common.model;

import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.athome.utils.Constants;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RoundedButtonViewState.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\b(\b\u0087\b\u0018\u00002\u00020\u00012\u00020\u0002B\u0093\u0001\b\u0007\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\u0016\b\u0002\u0010\r\u001a\u0010\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u000f\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0003\u0010\u0010\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0011\u0012\n\b\u0003\u0010\u0013\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0003\u0010\u0014\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u001a\u0010\u001c\u001a\u00020\t2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0011HÖ\u0003¢\u0006\u0004\b\u001c\u0010\u001dR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u001e\u001a\u0004\b\u001f\u0010\u0018R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010 \u001a\u0004\b!\u0010\"R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010#\u001a\u0004\b$\u0010%R\"\u0010\n\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\n\u0010&\u001a\u0004\b\n\u0010'\"\u0004\b(\u0010)R0\u0010\r\u001a\u0010\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\r\u0010*\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.R\u0019\u0010\u000e\u001a\u0004\u0018\u00010\u00038\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u001e\u001a\u0004\b/\u0010\u0018R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\u000f\u0010#\u001a\u0004\b0\u0010%R\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\u0010\u0010#\u001a\u0004\b1\u0010%R\u0019\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0006¢\u0006\f\n\u0004\b\u0012\u00102\u001a\u0004\b3\u00104R\u0019\u0010\u0013\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\u0013\u0010#\u001a\u0004\b5\u0010%R$\u0010\u0014\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010#\u001a\u0004\b6\u0010%\"\u0004\b7\u00108¨\u00069"}, d2 = {"Lcom/go/disney/disneycruise/common/model/RoundedButtonModel;", "Lcom/go/disney/disneycruise/common/model/RoundedButtonViewState;", "Ljava/io/Serializable;", "", "title", "Lcom/go/disney/disneycruise/common/model/RoundedButtonTheme;", "theme", "", "textAppearance", "", "isEnabled", "Lkotlin/Function1;", "", "onClickListener", "contentDescription", "marginStart", "marginEnd", "", "actionData", Constants.HEIGHT, "roundedButtonId", "<init>", "(Ljava/lang/String;Lcom/go/disney/disneycruise/common/model/RoundedButtonTheme;Ljava/lang/Integer;ZLkotlin/jvm/functions/Function1;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Object;Ljava/lang/Integer;Ljava/lang/Integer;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getTitle", "Lcom/go/disney/disneycruise/common/model/RoundedButtonTheme;", "getTheme", "()Lcom/go/disney/disneycruise/common/model/RoundedButtonTheme;", "Ljava/lang/Integer;", "getTextAppearance", "()Ljava/lang/Integer;", "Z", "()Z", "setEnabled", "(Z)V", "Lkotlin/jvm/functions/Function1;", "getOnClickListener", "()Lkotlin/jvm/functions/Function1;", "setOnClickListener", "(Lkotlin/jvm/functions/Function1;)V", "getContentDescription", "getMarginStart", "getMarginEnd", "Ljava/lang/Object;", "getActionData", "()Ljava/lang/Object;", "getHeight", "getRoundedButtonId", "setRoundedButtonId", "(Ljava/lang/Integer;)V", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final /* data */ class RoundedButtonModel extends RoundedButtonViewState implements Serializable {
    private final Object actionData;
    private final String contentDescription;
    private final Integer height;
    private boolean isEnabled;
    private final Integer marginEnd;
    private final Integer marginStart;
    private Function1<? super RoundedButtonViewState, Unit> onClickListener;
    private Integer roundedButtonId;
    private final Integer textAppearance;
    private final RoundedButtonTheme theme;
    private final String title;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public RoundedButtonModel(String str, RoundedButtonTheme roundedButtonTheme, Integer num, boolean z, Function1<? super RoundedButtonViewState, Unit> function1, String str2, Integer num2, Integer num3) {
        this(str, roundedButtonTheme, num, z, function1, str2, num2, num3, null, null, null, 1792, null);
        Intrinsics.checkNotNullParameter(roundedButtonTheme, "theme");
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RoundedButtonModel)) {
            return false;
        }
        RoundedButtonModel roundedButtonModel = (RoundedButtonModel) other;
        return Intrinsics.areEqual(this.title, roundedButtonModel.title) && this.theme == roundedButtonModel.theme && Intrinsics.areEqual(this.textAppearance, roundedButtonModel.textAppearance) && this.isEnabled == roundedButtonModel.isEnabled && Intrinsics.areEqual(this.onClickListener, roundedButtonModel.onClickListener) && Intrinsics.areEqual(this.contentDescription, roundedButtonModel.contentDescription) && Intrinsics.areEqual(this.marginStart, roundedButtonModel.marginStart) && Intrinsics.areEqual(this.marginEnd, roundedButtonModel.marginEnd) && Intrinsics.areEqual(this.actionData, roundedButtonModel.actionData) && Intrinsics.areEqual(this.height, roundedButtonModel.height) && Intrinsics.areEqual(this.roundedButtonId, roundedButtonModel.roundedButtonId);
    }

    public int hashCode() {
        String str = this.title;
        int iHashCode = (((str == null ? 0 : str.hashCode()) * 31) + this.theme.hashCode()) * 31;
        Integer num = this.textAppearance;
        int iHashCode2 = (((iHashCode + (num == null ? 0 : num.hashCode())) * 31) + Boolean.hashCode(this.isEnabled)) * 31;
        Function1<? super RoundedButtonViewState, Unit> function1 = this.onClickListener;
        int iHashCode3 = (iHashCode2 + (function1 == null ? 0 : function1.hashCode())) * 31;
        String str2 = this.contentDescription;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num2 = this.marginStart;
        int iHashCode5 = (iHashCode4 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.marginEnd;
        int iHashCode6 = (iHashCode5 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Object obj = this.actionData;
        int iHashCode7 = (iHashCode6 + (obj == null ? 0 : obj.hashCode())) * 31;
        Integer num4 = this.height;
        int iHashCode8 = (iHashCode7 + (num4 == null ? 0 : num4.hashCode())) * 31;
        Integer num5 = this.roundedButtonId;
        return iHashCode8 + (num5 != null ? num5.hashCode() : 0);
    }

    public String toString() {
        return "RoundedButtonModel(title=" + this.title + ", theme=" + this.theme + ", textAppearance=" + this.textAppearance + ", isEnabled=" + this.isEnabled + ", onClickListener=" + this.onClickListener + ", contentDescription=" + this.contentDescription + ", marginStart=" + this.marginStart + ", marginEnd=" + this.marginEnd + ", actionData=" + this.actionData + ", height=" + this.height + ", roundedButtonId=" + this.roundedButtonId + ')';
    }

    public final String getTitle() {
        return this.title;
    }

    public /* synthetic */ RoundedButtonModel(String str, RoundedButtonTheme roundedButtonTheme, Integer num, boolean z, Function1 function1, String str2, Integer num2, Integer num3, Object obj, Integer num4, Integer num5, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i & 2) != 0 ? RoundedButtonTheme.PRIMARY : roundedButtonTheme, (i & 4) != 0 ? null : num, (i & 8) != 0 ? true : z, (i & 16) != 0 ? null : function1, (i & 32) != 0 ? null : str2, (i & 64) != 0 ? null : num2, (i & 128) != 0 ? null : num3, (i & 256) != 0 ? null : obj, (i & 512) != 0 ? null : num4, (i & 1024) != 0 ? null : num5);
    }

    public final RoundedButtonTheme getTheme() {
        return this.theme;
    }

    public final Integer getTextAppearance() {
        return this.textAppearance;
    }

    /* JADX INFO: renamed from: isEnabled, reason: from getter */
    public final boolean getIsEnabled() {
        return this.isEnabled;
    }

    public final void setEnabled(boolean z) {
        this.isEnabled = z;
    }

    public final Function1<RoundedButtonViewState, Unit> getOnClickListener() {
        return this.onClickListener;
    }

    public final void setOnClickListener(Function1<? super RoundedButtonViewState, Unit> function1) {
        this.onClickListener = function1;
    }

    public final String getContentDescription() {
        return this.contentDescription;
    }

    public final Integer getMarginStart() {
        return this.marginStart;
    }

    public final Integer getMarginEnd() {
        return this.marginEnd;
    }

    public final Object getActionData() {
        return this.actionData;
    }

    public final Integer getHeight() {
        return this.height;
    }

    public final Integer getRoundedButtonId() {
        return this.roundedButtonId;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public RoundedButtonModel(String str, RoundedButtonTheme roundedButtonTheme, Integer num, boolean z, Function1<? super RoundedButtonViewState, Unit> function1, String str2, Integer num2, Integer num3, Object obj, Integer num4, Integer num5) {
        super(null);
        Intrinsics.checkNotNullParameter(roundedButtonTheme, "theme");
        this.title = str;
        this.theme = roundedButtonTheme;
        this.textAppearance = num;
        this.isEnabled = z;
        this.onClickListener = function1;
        this.contentDescription = str2;
        this.marginStart = num2;
        this.marginEnd = num3;
        this.actionData = obj;
        this.height = num4;
        this.roundedButtonId = num5;
    }
}
