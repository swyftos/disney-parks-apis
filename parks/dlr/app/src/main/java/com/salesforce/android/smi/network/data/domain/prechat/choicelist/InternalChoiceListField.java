package com.salesforce.android.smi.network.data.domain.prechat.choicelist;

import com.disney.wdpro.my_plans_ui.manager.EADetailsManagerImpl;
import com.salesforce.android.smi.network.data.domain.prechat.InternalPreChatField;
import com.salesforce.android.smi.network.data.domain.prechat.PreChatErrorType;
import com.salesforce.android.smi.network.data.domain.prechat.PreChatField;
import com.salesforce.android.smi.network.data.domain.prechat.PreChatFieldType;
import com.salesforce.android.smi.network.data.domain.prechat.PreChatLabels;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u00012\u00020\u0002Bs\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\u0006\u0012\u0006\u0010\u000e\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0011\u0012\b\b\u0002\u0010\u0012\u001a\u00020\f\u0012\b\b\u0002\u0010\u0013\u001a\u00020\f\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0015¢\u0006\u0004\b\u0016\u0010\u0017B!\b\u0016\u0012\u0006\u0010\u0018\u001a\u00020\u0019\u0012\u0006\u0010\u000e\u001a\u00020\u0004\u0012\u0006\u0010\u0014\u001a\u00020\u0015¢\u0006\u0004\b\u0016\u0010\u001aR\u0014\u0010\u000e\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u001a\u0010\u0014\u001a\u00020\u0015X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 ¨\u0006!"}, d2 = {"Lcom/salesforce/android/smi/network/data/domain/prechat/choicelist/InternalChoiceListField;", "Lcom/salesforce/android/smi/network/data/domain/prechat/choicelist/ChoiceListField;", "Lcom/salesforce/android/smi/network/data/domain/prechat/InternalPreChatField;", "name", "", "order", "", "labels", "Lcom/salesforce/android/smi/network/data/domain/prechat/PreChatLabels;", EADetailsManagerImpl.TYPE, "Lcom/salesforce/android/smi/network/data/domain/prechat/PreChatFieldType;", "required", "", "maxLength", "choiceListId", "userInput", "errorType", "Lcom/salesforce/android/smi/network/data/domain/prechat/PreChatErrorType;", "isHidden", "isEditable", "choiceList", "Lcom/salesforce/android/smi/network/data/domain/prechat/choicelist/ChoiceList;", "<init>", "(Ljava/lang/String;ILcom/salesforce/android/smi/network/data/domain/prechat/PreChatLabels;Lcom/salesforce/android/smi/network/data/domain/prechat/PreChatFieldType;ZILjava/lang/String;Ljava/lang/String;Lcom/salesforce/android/smi/network/data/domain/prechat/PreChatErrorType;ZZLcom/salesforce/android/smi/network/data/domain/prechat/choicelist/ChoiceList;)V", "preChatField", "Lcom/salesforce/android/smi/network/data/domain/prechat/PreChatField;", "(Lcom/salesforce/android/smi/network/data/domain/prechat/PreChatField;Ljava/lang/String;Lcom/salesforce/android/smi/network/data/domain/prechat/choicelist/ChoiceList;)V", "getChoiceListId", "()Ljava/lang/String;", "getChoiceList", "()Lcom/salesforce/android/smi/network/data/domain/prechat/choicelist/ChoiceList;", "setChoiceList", "(Lcom/salesforce/android/smi/network/data/domain/prechat/choicelist/ChoiceList;)V", "data_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class InternalChoiceListField extends InternalPreChatField implements ChoiceListField {

    @NotNull
    private transient ChoiceList choiceList;

    @NotNull
    private final String choiceListId;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InternalChoiceListField(@NotNull String str, int i, @NotNull PreChatLabels preChatLabels, @NotNull PreChatFieldType preChatFieldType, boolean z, int i2, @NotNull String str2, @NotNull String str3, @NotNull PreChatErrorType preChatErrorType, boolean z2, boolean z3, @NotNull ChoiceList choiceList) {
        super(str, i, preChatLabels, preChatFieldType, z, i2, str3, preChatErrorType, z2, z3);
        Intrinsics.checkNotNullParameter(str, "name");
        Intrinsics.checkNotNullParameter(preChatLabels, "labels");
        Intrinsics.checkNotNullParameter(preChatFieldType, EADetailsManagerImpl.TYPE);
        Intrinsics.checkNotNullParameter(str2, "choiceListId");
        Intrinsics.checkNotNullParameter(str3, "userInput");
        Intrinsics.checkNotNullParameter(preChatErrorType, "errorType");
        Intrinsics.checkNotNullParameter(choiceList, "choiceList");
        this.choiceListId = str2;
        this.choiceList = choiceList;
    }

    @Override // com.salesforce.android.smi.network.data.domain.prechat.choicelist.ChoiceListField
    @NotNull
    public ChoiceList getChoiceList() {
        return this.choiceList;
    }

    @Override // com.salesforce.android.smi.network.data.domain.prechat.choicelist.ChoiceListField
    @NotNull
    public String getChoiceListId() {
        return this.choiceListId;
    }

    @Override // com.salesforce.android.smi.network.data.domain.prechat.choicelist.ChoiceListField
    public void setChoiceList(@NotNull ChoiceList choiceList) {
        Intrinsics.checkNotNullParameter(choiceList, "<set-?>");
        this.choiceList = choiceList;
    }

    public /* synthetic */ InternalChoiceListField(String str, int i, PreChatLabels preChatLabels, PreChatFieldType preChatFieldType, boolean z, int i2, String str2, String str3, PreChatErrorType preChatErrorType, boolean z2, boolean z3, ChoiceList choiceList, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        String str4;
        ChoiceList choiceList2;
        PreChatFieldType preChatFieldType2 = (i3 & 8) != 0 ? PreChatFieldType.ChoiceList : preChatFieldType;
        String str5 = (i3 & 128) != 0 ? "" : str3;
        PreChatErrorType preChatErrorType2 = (i3 & 256) != 0 ? PreChatErrorType.None : preChatErrorType;
        boolean z4 = (i3 & 512) != 0 ? false : z2;
        boolean z5 = (i3 & 1024) != 0 ? true : z3;
        if ((i3 & 2048) != 0) {
            str4 = str2;
            choiceList2 = new ChoiceList(str4, null, 2, null);
        } else {
            str4 = str2;
            choiceList2 = choiceList;
        }
        this(str, i, preChatLabels, preChatFieldType2, z, i2, str4, str5, preChatErrorType2, z4, z5, choiceList2);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public InternalChoiceListField(@NotNull PreChatField preChatField, @NotNull String str, @NotNull ChoiceList choiceList) {
        this(preChatField.getName(), preChatField.getOrder(), preChatField.getLabels(), preChatField.getType(), preChatField.getRequired(), preChatField.getMaxLength(), str, preChatField.getUserInput(), preChatField.getErrorType(), preChatField.getIsHidden(), preChatField.getIsEditable(), choiceList);
        Intrinsics.checkNotNullParameter(preChatField, "preChatField");
        Intrinsics.checkNotNullParameter(str, "choiceListId");
        Intrinsics.checkNotNullParameter(choiceList, "choiceList");
    }
}
