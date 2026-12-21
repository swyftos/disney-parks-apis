package com.disney.wdpro.profile_ui.model;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.wdpro.profile_ui.model.adapter_items.UiAvatar;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: AvatarSorter.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J#\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0007À\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/profile_ui/model/AvatarSorter;", "", "", "Lcom/disney/wdpro/profile_ui/model/adapter_items/UiAvatar;", "avatars", "sort", "(Ljava/util/List;)Ljava/util/List;", "profile-ui_release"}, k = 1, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public interface AvatarSorter {
    List<UiAvatar> sort(List<UiAvatar> avatars);
}
