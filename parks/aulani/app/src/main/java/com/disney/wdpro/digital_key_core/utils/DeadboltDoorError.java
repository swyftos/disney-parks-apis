package com.disney.wdpro.digital_key_core.utils;

import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.adobe.marketing.mobile.messaging.MessagingConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Error.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0002\u0010\bR\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\u000bR\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0096\u0004¢\u0006\n\n\u0002\u0010\u000e\u001a\u0004\b\f\u0010\r¨\u0006\u000f"}, d2 = {"Lcom/disney/wdpro/digital_key_core/utils/DeadboltDoorError;", "Lcom/disney/wdpro/digital_key_core/utils/Error;", "code", "", "isRetriable", "", MessagingConstants.Inbox.UIKeys.MESSAGE, "", "(Ljava/lang/String;ZLjava/lang/Integer;)V", "getCode", "()Ljava/lang/String;", "()Z", "getMessage", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "digital-key-core_release"}, k = 1, mv = {1, 8, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public final class DeadboltDoorError extends Error {
    private final String code;
    private final boolean isRetriable;
    private final Integer message;

    public /* synthetic */ DeadboltDoorError(String str, boolean z, Integer num, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, z, (i & 4) != 0 ? null : num);
    }

    @Override // com.disney.wdpro.digital_key_core.utils.Error
    public String getCode() {
        return this.code;
    }

    @Override // com.disney.wdpro.digital_key_core.utils.Error
    /* JADX INFO: renamed from: isRetriable, reason: from getter */
    public boolean getIsRetriable() {
        return this.isRetriable;
    }

    @Override // com.disney.wdpro.digital_key_core.utils.Error
    public Integer getMessage() {
        return this.message;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DeadboltDoorError(String str, boolean z, Integer num) {
        super(str, z, num);
        Intrinsics.checkNotNullParameter(str, "code");
        this.code = str;
        this.isRetriable = z;
        this.message = num;
    }
}
