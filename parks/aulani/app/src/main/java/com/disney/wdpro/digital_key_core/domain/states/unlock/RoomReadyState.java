package com.disney.wdpro.digital_key_core.domain.states.unlock;

import android.content.Context;
import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.disney.wdpro.digital_key_core.R;
import com.disney.wdpro.digital_key_core.domain.states.Active;
import com.disney.wdpro.digital_key_core.domain.states.DigitalKeyButtonInfo;
import com.disney.wdpro.digital_key_core.domain.states.DigitalKeyState;
import com.disney.wdpro.digital_key_core.domain.states.TypeState;
import com.disney.wdpro.digital_key_core.utils.ButtonActionNames;
import com.disney.wdpro.digital_key_core.utils.ButtonStyle;
import com.disney.wdpro.digital_key_core.utils.ConstantsKt;
import com.disney.wdpro.digital_key_core.utils.OutlineTypes;
import com.disney.wdpro.facility.model.ResortConfigurationModel;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RoomReadyState.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00068VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\tR\u0016\u0010\n\u001a\u0004\u0018\u00010\u000b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\rR\u0016\u0010\u000e\u001a\u0004\u0018\u00010\u000b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\rR\u0014\u0010\u0010\u001a\u00020\u000b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\rR\u0016\u0010\u0012\u001a\u0004\u0018\u00010\u00138VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/digital_key_core/domain/states/unlock/RoomReadyState;", "Lcom/disney/wdpro/digital_key_core/domain/states/DigitalKeyState;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "footerButtons", "", "Lcom/disney/wdpro/digital_key_core/domain/states/DigitalKeyButtonInfo;", "getFooterButtons", "()Ljava/util/List;", ResortConfigurationModel.HEADER_TITLE_KEY, "", "getHeaderTitle", "()Ljava/lang/String;", "outlineType", "getOutlineType", "state", "getState", "type", "Lcom/disney/wdpro/digital_key_core/domain/states/TypeState;", "getType", "()Lcom/disney/wdpro/digital_key_core/domain/states/TypeState;", "digital-key-core_release"}, k = 1, mv = {1, 8, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public final class RoomReadyState extends DigitalKeyState {
    private final Context context;

    public RoomReadyState(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
    }

    @Override // com.disney.wdpro.digital_key_core.domain.states.DigitalKeyState
    public String getState() {
        return ConstantsKt.ROOM_READY_STATE;
    }

    @Override // com.disney.wdpro.digital_key_core.domain.states.DigitalKeyState
    public TypeState getType() {
        return Active.INSTANCE;
    }

    @Override // com.disney.wdpro.digital_key_core.domain.states.DigitalKeyState
    public String getHeaderTitle() {
        return this.context.getResources().getString(R.string.hold_your_phone);
    }

    @Override // com.disney.wdpro.digital_key_core.domain.states.DigitalKeyState
    public List<DigitalKeyButtonInfo> getFooterButtons() {
        return CollectionsKt.listOf(new DigitalKeyButtonInfo(this.context.getResources().getString(R.string.show_room_number), ButtonActionNames.SHOW_ROOM_NUMBER, null, ButtonStyle.PRIMARY, 4, null));
    }

    @Override // com.disney.wdpro.digital_key_core.domain.states.DigitalKeyState
    public String getOutlineType() {
        return OutlineTypes.SCANNING;
    }
}
