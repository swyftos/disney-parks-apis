package com.disney.wdpro.opp.dine.mvvm.inventory_check.presentation.components;

import com.disney.wdpro.opp.dine.mvvm.home.domain.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.opp.dine.mvvm.inventory_check.domain.use_case.InventoryCheckUseCase;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b%\b\u0087\b\u0018\u00002\u00020\u0001Bm\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\f\u001a\u00020\r\u0012\u000e\b\u0002\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u0011\u0012\u0006\u0010\u0012\u001a\u00020\u0013¢\u0006\u0004\b\u0014\u0010\u0015J\u0006\u0010(\u001a\u00020\u0005J\t\u0010)\u001a\u00020\u0003HÆ\u0003J\t\u0010*\u001a\u00020\u0005HÆ\u0003J\t\u0010+\u001a\u00020\u0005HÆ\u0003J\u000b\u0010,\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010-\u001a\u0004\u0018\u00010\nHÆ\u0003J\u000b\u0010.\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010/\u001a\u00020\rHÆ\u0003J\u000f\u00100\u001a\b\u0012\u0004\u0012\u00020\u00050\u000fHÆ\u0003J\t\u00101\u001a\u00020\u0011HÆ\u0003J\t\u00102\u001a\u00020\u0013HÆ\u0003Jy\u00103\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\f\u001a\u00020\r2\u000e\b\u0002\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\u00112\b\b\u0002\u0010\u0012\u001a\u00020\u0013HÆ\u0001J\u0013\u00104\u001a\u00020\u00032\b\u00105\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00106\u001a\u00020\u0011HÖ\u0001J\t\u00107\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0019R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0019R\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0017\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u000f¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u0011\u0010\u0010\u001a\u00020\u0011¢\u0006\b\n\u0000\u001a\u0004\b$\u0010%R\u0011\u0010\u0012\u001a\u00020\u0013¢\u0006\b\n\u0000\u001a\u0004\b&\u0010'¨\u00068"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/inventory_check/presentation/components/MobileOrderInventoryCheckDialogModel;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "display", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "bodyText", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "headerText", "allUnavailableCtaCopy", "Lcom/disney/wdpro/opp/dine/mvvm/inventory_check/presentation/components/AllUnavailableCtaCopy;", "unavailableCtaCopy", "Lcom/disney/wdpro/opp/dine/mvvm/inventory_check/presentation/components/UnavailableCtaCopy;", "bulletChar", "buttonType", "Lcom/disney/wdpro/opp/dine/mvvm/inventory_check/presentation/components/ButtonType;", "bulletList", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "numberOfItemsUnavailable", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "screen", "Lcom/disney/wdpro/opp/dine/mvvm/inventory_check/domain/use_case/InventoryCheckUseCase$Screen;", "<init>", "(ZLjava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/opp/dine/mvvm/inventory_check/presentation/components/AllUnavailableCtaCopy;Lcom/disney/wdpro/opp/dine/mvvm/inventory_check/presentation/components/UnavailableCtaCopy;Ljava/lang/String;Lcom/disney/wdpro/opp/dine/mvvm/inventory_check/presentation/components/ButtonType;Ljava/util/List;ILcom/disney/wdpro/opp/dine/mvvm/inventory_check/domain/use_case/InventoryCheckUseCase$Screen;)V", "getDisplay", "()Z", "getBodyText", "()Ljava/lang/String;", "getHeaderText", "getAllUnavailableCtaCopy", "()Lcom/disney/wdpro/opp/dine/mvvm/inventory_check/presentation/components/AllUnavailableCtaCopy;", "getUnavailableCtaCopy", "()Lcom/disney/wdpro/opp/dine/mvvm/inventory_check/presentation/components/UnavailableCtaCopy;", "getBulletChar", "getButtonType", "()Lcom/disney/wdpro/opp/dine/mvvm/inventory_check/presentation/components/ButtonType;", "getBulletList", "()Ljava/util/List;", "getNumberOfItemsUnavailable", "()I", "getScreen", "()Lcom/disney/wdpro/opp/dine/mvvm/inventory_check/domain/use_case/InventoryCheckUseCase$Screen;", "getFullMessage", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "copy", "equals", "other", "hashCode", "toString", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMobileOrderInventoryCheckDialog.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MobileOrderInventoryCheckDialog.kt\ncom/disney/wdpro/opp/dine/mvvm/inventory_check/presentation/components/MobileOrderInventoryCheckDialogModel\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,307:1\n1869#2,2:308\n*S KotlinDebug\n*F\n+ 1 MobileOrderInventoryCheckDialog.kt\ncom/disney/wdpro/opp/dine/mvvm/inventory_check/presentation/components/MobileOrderInventoryCheckDialogModel\n*L\n62#1:308,2\n*E\n"})
public final /* data */ class MobileOrderInventoryCheckDialogModel {
    public static final int $stable = 8;

    @Nullable
    private final AllUnavailableCtaCopy allUnavailableCtaCopy;

    @NotNull
    private final String bodyText;

    @Nullable
    private final String bulletChar;

    @NotNull
    private final List<String> bulletList;

    @NotNull
    private final ButtonType buttonType;
    private final boolean display;

    @NotNull
    private final String headerText;
    private final int numberOfItemsUnavailable;

    @NotNull
    private final InventoryCheckUseCase.Screen screen;

    @Nullable
    private final UnavailableCtaCopy unavailableCtaCopy;

    public MobileOrderInventoryCheckDialogModel(boolean z, @NotNull String str, @NotNull String str2, @Nullable AllUnavailableCtaCopy allUnavailableCtaCopy, @Nullable UnavailableCtaCopy unavailableCtaCopy, @Nullable String str3, @NotNull ButtonType buttonType, @NotNull List<String> list, int i, @NotNull InventoryCheckUseCase.Screen screen) {
        Intrinsics.checkNotNullParameter(str, "bodyText");
        Intrinsics.checkNotNullParameter(str2, "headerText");
        Intrinsics.checkNotNullParameter(buttonType, "buttonType");
        Intrinsics.checkNotNullParameter(list, "bulletList");
        Intrinsics.checkNotNullParameter(screen, "screen");
        this.display = z;
        this.bodyText = str;
        this.headerText = str2;
        this.allUnavailableCtaCopy = allUnavailableCtaCopy;
        this.unavailableCtaCopy = unavailableCtaCopy;
        this.bulletChar = str3;
        this.buttonType = buttonType;
        this.bulletList = list;
        this.numberOfItemsUnavailable = i;
        this.screen = screen;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ MobileOrderInventoryCheckDialogModel copy$default(MobileOrderInventoryCheckDialogModel mobileOrderInventoryCheckDialogModel, boolean z, String str, String str2, AllUnavailableCtaCopy allUnavailableCtaCopy, UnavailableCtaCopy unavailableCtaCopy, String str3, ButtonType buttonType, List list, int i, InventoryCheckUseCase.Screen screen, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            z = mobileOrderInventoryCheckDialogModel.display;
        }
        if ((i2 & 2) != 0) {
            str = mobileOrderInventoryCheckDialogModel.bodyText;
        }
        if ((i2 & 4) != 0) {
            str2 = mobileOrderInventoryCheckDialogModel.headerText;
        }
        if ((i2 & 8) != 0) {
            allUnavailableCtaCopy = mobileOrderInventoryCheckDialogModel.allUnavailableCtaCopy;
        }
        if ((i2 & 16) != 0) {
            unavailableCtaCopy = mobileOrderInventoryCheckDialogModel.unavailableCtaCopy;
        }
        if ((i2 & 32) != 0) {
            str3 = mobileOrderInventoryCheckDialogModel.bulletChar;
        }
        if ((i2 & 64) != 0) {
            buttonType = mobileOrderInventoryCheckDialogModel.buttonType;
        }
        if ((i2 & 128) != 0) {
            list = mobileOrderInventoryCheckDialogModel.bulletList;
        }
        if ((i2 & 256) != 0) {
            i = mobileOrderInventoryCheckDialogModel.numberOfItemsUnavailable;
        }
        if ((i2 & 512) != 0) {
            screen = mobileOrderInventoryCheckDialogModel.screen;
        }
        int i3 = i;
        InventoryCheckUseCase.Screen screen2 = screen;
        ButtonType buttonType2 = buttonType;
        List list2 = list;
        UnavailableCtaCopy unavailableCtaCopy2 = unavailableCtaCopy;
        String str4 = str3;
        return mobileOrderInventoryCheckDialogModel.copy(z, str, str2, allUnavailableCtaCopy, unavailableCtaCopy2, str4, buttonType2, list2, i3, screen2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getDisplay() {
        return this.display;
    }

    @NotNull
    /* JADX INFO: renamed from: component10, reason: from getter */
    public final InventoryCheckUseCase.Screen getScreen() {
        return this.screen;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getBodyText() {
        return this.bodyText;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getHeaderText() {
        return this.headerText;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final AllUnavailableCtaCopy getAllUnavailableCtaCopy() {
        return this.allUnavailableCtaCopy;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final UnavailableCtaCopy getUnavailableCtaCopy() {
        return this.unavailableCtaCopy;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getBulletChar() {
        return this.bulletChar;
    }

    @NotNull
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final ButtonType getButtonType() {
        return this.buttonType;
    }

    @NotNull
    public final List<String> component8() {
        return this.bulletList;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final int getNumberOfItemsUnavailable() {
        return this.numberOfItemsUnavailable;
    }

    @NotNull
    public final MobileOrderInventoryCheckDialogModel copy(boolean display, @NotNull String bodyText, @NotNull String headerText, @Nullable AllUnavailableCtaCopy allUnavailableCtaCopy, @Nullable UnavailableCtaCopy unavailableCtaCopy, @Nullable String bulletChar, @NotNull ButtonType buttonType, @NotNull List<String> bulletList, int numberOfItemsUnavailable, @NotNull InventoryCheckUseCase.Screen screen) {
        Intrinsics.checkNotNullParameter(bodyText, "bodyText");
        Intrinsics.checkNotNullParameter(headerText, "headerText");
        Intrinsics.checkNotNullParameter(buttonType, "buttonType");
        Intrinsics.checkNotNullParameter(bulletList, "bulletList");
        Intrinsics.checkNotNullParameter(screen, "screen");
        return new MobileOrderInventoryCheckDialogModel(display, bodyText, headerText, allUnavailableCtaCopy, unavailableCtaCopy, bulletChar, buttonType, bulletList, numberOfItemsUnavailable, screen);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MobileOrderInventoryCheckDialogModel)) {
            return false;
        }
        MobileOrderInventoryCheckDialogModel mobileOrderInventoryCheckDialogModel = (MobileOrderInventoryCheckDialogModel) other;
        return this.display == mobileOrderInventoryCheckDialogModel.display && Intrinsics.areEqual(this.bodyText, mobileOrderInventoryCheckDialogModel.bodyText) && Intrinsics.areEqual(this.headerText, mobileOrderInventoryCheckDialogModel.headerText) && Intrinsics.areEqual(this.allUnavailableCtaCopy, mobileOrderInventoryCheckDialogModel.allUnavailableCtaCopy) && Intrinsics.areEqual(this.unavailableCtaCopy, mobileOrderInventoryCheckDialogModel.unavailableCtaCopy) && Intrinsics.areEqual(this.bulletChar, mobileOrderInventoryCheckDialogModel.bulletChar) && this.buttonType == mobileOrderInventoryCheckDialogModel.buttonType && Intrinsics.areEqual(this.bulletList, mobileOrderInventoryCheckDialogModel.bulletList) && this.numberOfItemsUnavailable == mobileOrderInventoryCheckDialogModel.numberOfItemsUnavailable && this.screen == mobileOrderInventoryCheckDialogModel.screen;
    }

    @Nullable
    public final AllUnavailableCtaCopy getAllUnavailableCtaCopy() {
        return this.allUnavailableCtaCopy;
    }

    @NotNull
    public final String getBodyText() {
        return this.bodyText;
    }

    @Nullable
    public final String getBulletChar() {
        return this.bulletChar;
    }

    @NotNull
    public final List<String> getBulletList() {
        return this.bulletList;
    }

    @NotNull
    public final ButtonType getButtonType() {
        return this.buttonType;
    }

    public final boolean getDisplay() {
        return this.display;
    }

    @NotNull
    public final String getFullMessage() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.bodyText);
        sb.append('\n');
        for (String str : this.bulletList) {
            String str2 = this.bulletChar;
            if (str2 == null) {
                str2 = FetchHomeLocationsUseCaseImpl.EMPTY_STRING;
            }
            sb.append(str2 + " " + str);
            sb.append('\n');
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    @NotNull
    public final String getHeaderText() {
        return this.headerText;
    }

    public final int getNumberOfItemsUnavailable() {
        return this.numberOfItemsUnavailable;
    }

    @NotNull
    public final InventoryCheckUseCase.Screen getScreen() {
        return this.screen;
    }

    @Nullable
    public final UnavailableCtaCopy getUnavailableCtaCopy() {
        return this.unavailableCtaCopy;
    }

    public int hashCode() {
        int iHashCode = ((((Boolean.hashCode(this.display) * 31) + this.bodyText.hashCode()) * 31) + this.headerText.hashCode()) * 31;
        AllUnavailableCtaCopy allUnavailableCtaCopy = this.allUnavailableCtaCopy;
        int iHashCode2 = (iHashCode + (allUnavailableCtaCopy == null ? 0 : allUnavailableCtaCopy.hashCode())) * 31;
        UnavailableCtaCopy unavailableCtaCopy = this.unavailableCtaCopy;
        int iHashCode3 = (iHashCode2 + (unavailableCtaCopy == null ? 0 : unavailableCtaCopy.hashCode())) * 31;
        String str = this.bulletChar;
        return ((((((((iHashCode3 + (str != null ? str.hashCode() : 0)) * 31) + this.buttonType.hashCode()) * 31) + this.bulletList.hashCode()) * 31) + Integer.hashCode(this.numberOfItemsUnavailable)) * 31) + this.screen.hashCode();
    }

    @NotNull
    public String toString() {
        return "MobileOrderInventoryCheckDialogModel(display=" + this.display + ", bodyText=" + this.bodyText + ", headerText=" + this.headerText + ", allUnavailableCtaCopy=" + this.allUnavailableCtaCopy + ", unavailableCtaCopy=" + this.unavailableCtaCopy + ", bulletChar=" + this.bulletChar + ", buttonType=" + this.buttonType + ", bulletList=" + this.bulletList + ", numberOfItemsUnavailable=" + this.numberOfItemsUnavailable + ", screen=" + this.screen + ")";
    }

    public /* synthetic */ MobileOrderInventoryCheckDialogModel(boolean z, String str, String str2, AllUnavailableCtaCopy allUnavailableCtaCopy, UnavailableCtaCopy unavailableCtaCopy, String str3, ButtonType buttonType, List list, int i, InventoryCheckUseCase.Screen screen, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(z, str, str2, (i2 & 8) != 0 ? null : allUnavailableCtaCopy, (i2 & 16) != 0 ? null : unavailableCtaCopy, (i2 & 32) != 0 ? null : str3, (i2 & 64) != 0 ? ButtonType.Primary : buttonType, (i2 & 128) != 0 ? CollectionsKt.emptyList() : list, i, screen);
    }
}
