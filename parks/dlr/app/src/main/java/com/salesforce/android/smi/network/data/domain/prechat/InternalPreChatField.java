package com.salesforce.android.smi.network.data.domain.prechat;

import android.telephony.PhoneNumberUtils;
import com.disney.wdpro.my_plans_ui.manager.EADetailsManagerImpl;
import com.salesforce.android.smi.network.data.domain.prechat.InternalPreChatField;
import java.util.regex.Pattern;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import org.jetbrains.annotations.NotNull;
import x4.f;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b!\n\u0002\u0018\u0002\n\u0000\b\u0016\u0018\u00002\u00020\u0001Ba\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\u0005\u0012\b\b\u0002\u0010\r\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u000f\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u000b\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u000b¢\u0006\u0004\b\u0012\u0010\u0013J\b\u0010)\u001a\u00020\u000bH\u0016J\b\u0010*\u001a\u00020\u000fH\u0016J\u0010\u0010+\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\u0003H\u0002J\u0010\u0010,\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\u0003H\u0002J\u0010\u0010-\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\u0003H\u0002J\u0018\u0010.\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u000bH\u0002J\u001e\u0010/\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\u000f2\f\u00100\u001a\b\u0012\u0004\u0012\u00020\u000b01H\u0002R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0006\u001a\u00020\u0007X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0014\u0010\b\u001a\u00020\tX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0014\u0010\n\u001a\u00020\u000bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0014\u0010\f\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0017R\u001a\u0010\r\u001a\u00020\u0003X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010\u0015\"\u0004\b \u0010!R\u001a\u0010\u000e\u001a\u00020\u000fX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R\u001a\u0010\u0010\u001a\u00020\u000bX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u001d\"\u0004\b&\u0010'R\u001a\u0010\u0011\u001a\u00020\u000bX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u001d\"\u0004\b(\u0010'¨\u00062"}, d2 = {"Lcom/salesforce/android/smi/network/data/domain/prechat/InternalPreChatField;", "Lcom/salesforce/android/smi/network/data/domain/prechat/PreChatField;", "name", "", "order", "", "labels", "Lcom/salesforce/android/smi/network/data/domain/prechat/PreChatLabels;", EADetailsManagerImpl.TYPE, "Lcom/salesforce/android/smi/network/data/domain/prechat/PreChatFieldType;", "required", "", "maxLength", "userInput", "errorType", "Lcom/salesforce/android/smi/network/data/domain/prechat/PreChatErrorType;", "isHidden", "isEditable", "<init>", "(Ljava/lang/String;ILcom/salesforce/android/smi/network/data/domain/prechat/PreChatLabels;Lcom/salesforce/android/smi/network/data/domain/prechat/PreChatFieldType;ZILjava/lang/String;Lcom/salesforce/android/smi/network/data/domain/prechat/PreChatErrorType;ZZ)V", "getName", "()Ljava/lang/String;", "getOrder", "()I", "getLabels", "()Lcom/salesforce/android/smi/network/data/domain/prechat/PreChatLabels;", "getType", "()Lcom/salesforce/android/smi/network/data/domain/prechat/PreChatFieldType;", "getRequired", "()Z", "getMaxLength", "getUserInput", "setUserInput", "(Ljava/lang/String;)V", "getErrorType", "()Lcom/salesforce/android/smi/network/data/domain/prechat/PreChatErrorType;", "setErrorType", "(Lcom/salesforce/android/smi/network/data/domain/prechat/PreChatErrorType;)V", "setHidden", "(Z)V", "setEditable", "isValid", "validate", "isValidEmail", "isValidPhone", "isNumeric", "isValidCheckBox", "validateType", "predicate", "Lkotlin/Function0;", "data_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public class InternalPreChatField implements PreChatField {

    @NotNull
    private PreChatErrorType errorType;
    private boolean isEditable;
    private boolean isHidden;

    @NotNull
    private final PreChatLabels labels;
    private final int maxLength;

    @NotNull
    private final String name;
    private final int order;
    private final boolean required;

    @NotNull
    private final PreChatFieldType type;

    @NotNull
    private String userInput;

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[PreChatFieldType.values().length];
            try {
                iArr[PreChatFieldType.Email.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[PreChatFieldType.Number.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[PreChatFieldType.Phone.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[PreChatFieldType.Checkbox.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public InternalPreChatField(@NotNull String str, int i, @NotNull PreChatLabels preChatLabels, @NotNull PreChatFieldType preChatFieldType, boolean z, int i2, @NotNull String str2, @NotNull PreChatErrorType preChatErrorType, boolean z2, boolean z3) {
        Intrinsics.checkNotNullParameter(str, "name");
        Intrinsics.checkNotNullParameter(preChatLabels, "labels");
        Intrinsics.checkNotNullParameter(preChatFieldType, EADetailsManagerImpl.TYPE);
        Intrinsics.checkNotNullParameter(str2, "userInput");
        Intrinsics.checkNotNullParameter(preChatErrorType, "errorType");
        this.name = str;
        this.order = i;
        this.labels = preChatLabels;
        this.type = preChatFieldType;
        this.required = z;
        this.maxLength = i2;
        this.userInput = str2;
        this.errorType = preChatErrorType;
        this.isHidden = z2;
        this.isEditable = z3;
    }

    private final PreChatErrorType isNumeric(final String userInput) {
        return validateType(PreChatErrorType.NumberFormat, new Function0() { // from class: ji0.c
            public final Object invoke() {
                return Boolean.valueOf(InternalPreChatField.isNumeric$lambda$0(userInput));
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean isNumeric$lambda$0(String str) {
        try {
            Double.parseDouble(str);
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    private final PreChatErrorType isValidCheckBox(final String userInput, final boolean required) {
        return validateType(PreChatErrorType.RequiredField, new Function0() { // from class: ji0.d
            public final Object invoke() {
                return Boolean.valueOf(InternalPreChatField.isValidCheckBox$lambda$0(required, userInput));
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean isValidCheckBox$lambda$0(boolean z, String str) {
        return (z && Intrinsics.areEqual(str, "true")) || !z;
    }

    private final PreChatErrorType isValidEmail(final String userInput) {
        return validateType(PreChatErrorType.EmailFormat, new Function0() { // from class: ji0.a
            public final Object invoke() {
                return Boolean.valueOf(InternalPreChatField.isValidEmail$lambda$0(userInput));
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean isValidEmail$lambda$0(String str) {
        Pattern pattern = f.j;
        Intrinsics.checkNotNullExpressionValue(pattern, "EMAIL_ADDRESS");
        return new Regex(pattern).matches(str);
    }

    private final PreChatErrorType isValidPhone(final String userInput) {
        return validateType(PreChatErrorType.PhoneFormat, new Function0() { // from class: ji0.b
            public final Object invoke() {
                return Boolean.valueOf(PhoneNumberUtils.isGlobalPhoneNumber(userInput));
            }
        });
    }

    private final PreChatErrorType validateType(PreChatErrorType errorType, Function0<Boolean> predicate) {
        return ((Boolean) predicate.invoke()).booleanValue() ? PreChatErrorType.None : errorType;
    }

    @Override // com.salesforce.android.smi.network.data.domain.prechat.PreChatField, com.salesforce.android.smi.network.data.domain.prechat.FormField
    @NotNull
    public PreChatErrorType getErrorType() {
        return this.errorType;
    }

    @Override // com.salesforce.android.smi.network.data.domain.prechat.PreChatField
    @NotNull
    public PreChatLabels getLabels() {
        return this.labels;
    }

    @Override // com.salesforce.android.smi.network.data.domain.prechat.PreChatField
    public int getMaxLength() {
        return this.maxLength;
    }

    @Override // com.salesforce.android.smi.network.data.domain.prechat.PreChatField
    @NotNull
    public String getName() {
        return this.name;
    }

    @Override // com.salesforce.android.smi.network.data.domain.prechat.PreChatField
    public int getOrder() {
        return this.order;
    }

    @Override // com.salesforce.android.smi.network.data.domain.prechat.PreChatField
    public boolean getRequired() {
        return this.required;
    }

    @Override // com.salesforce.android.smi.network.data.domain.prechat.PreChatField
    @NotNull
    public PreChatFieldType getType() {
        return this.type;
    }

    @Override // com.salesforce.android.smi.network.data.domain.prechat.PreChatField, com.salesforce.android.smi.network.data.domain.prechat.FormField
    @NotNull
    public String getUserInput() {
        return this.userInput;
    }

    @Override // com.salesforce.android.smi.network.data.domain.prechat.PreChatField
    /* JADX INFO: renamed from: isEditable, reason: from getter */
    public boolean getIsEditable() {
        return this.isEditable;
    }

    @Override // com.salesforce.android.smi.network.data.domain.prechat.PreChatField, com.salesforce.android.smi.network.data.domain.prechat.FormField
    /* JADX INFO: renamed from: isHidden, reason: from getter */
    public boolean getIsHidden() {
        return this.isHidden;
    }

    @Override // com.salesforce.android.smi.network.data.domain.prechat.PreChatField, com.salesforce.android.smi.network.data.domain.prechat.FormField
    public boolean isValid() {
        return validate() == PreChatErrorType.None;
    }

    @Override // com.salesforce.android.smi.network.data.domain.prechat.PreChatField
    public void setEditable(boolean z) {
        this.isEditable = z;
    }

    @Override // com.salesforce.android.smi.network.data.domain.prechat.PreChatField, com.salesforce.android.smi.network.data.domain.prechat.FormField
    public void setErrorType(@NotNull PreChatErrorType preChatErrorType) {
        Intrinsics.checkNotNullParameter(preChatErrorType, "<set-?>");
        this.errorType = preChatErrorType;
    }

    @Override // com.salesforce.android.smi.network.data.domain.prechat.PreChatField, com.salesforce.android.smi.network.data.domain.prechat.FormField
    public void setHidden(boolean z) {
        this.isHidden = z;
    }

    @Override // com.salesforce.android.smi.network.data.domain.prechat.PreChatField, com.salesforce.android.smi.network.data.domain.prechat.FormField
    public void setUserInput(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.userInput = str;
    }

    @Override // com.salesforce.android.smi.network.data.domain.prechat.PreChatField, com.salesforce.android.smi.network.data.domain.prechat.FormField
    @NotNull
    public PreChatErrorType validate() {
        if (getRequired() && getUserInput().length() == 0) {
            return PreChatErrorType.RequiredField;
        }
        if (!getRequired() && getUserInput().length() == 0) {
            return PreChatErrorType.None;
        }
        if (getUserInput().length() > getMaxLength()) {
            return PreChatErrorType.MaxLength;
        }
        int i = WhenMappings.$EnumSwitchMapping$0[getType().ordinal()];
        if (i == 1) {
            return isValidEmail(getUserInput());
        }
        if (i == 2) {
            return isNumeric(getUserInput());
        }
        if (i != 3) {
            return i != 4 ? PreChatErrorType.None : isValidCheckBox(getUserInput(), getRequired());
        }
        return isValidPhone(getUserInput());
    }

    public /* synthetic */ InternalPreChatField(String str, int i, PreChatLabels preChatLabels, PreChatFieldType preChatFieldType, boolean z, int i2, String str2, PreChatErrorType preChatErrorType, boolean z2, boolean z3, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, i, (i3 & 4) != 0 ? new PreChatLabels(null, 1, null) : preChatLabels, preChatFieldType, z, i2, (i3 & 64) != 0 ? "" : str2, (i3 & 128) != 0 ? PreChatErrorType.None : preChatErrorType, (i3 & 256) != 0 ? false : z2, (i3 & 512) != 0 ? true : z3);
    }
}
