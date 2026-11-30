package com.disney.wdpro.profile_ui.utils;

import com.disney.wdpro.profile_ui.model.adapter_items.UiAvatar;
import com.disney.wdpro.service.model.Avatar;
import com.go.disney.disneycruise.athome.utils.Constants;
import com.google.common.base.Function;
import java.util.List;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: AvatarUtils.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0014\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004H\u0007J$\u0010\u0007\u001a\u0004\u0018\u00010\b2\b\u0010\t\u001a\u0004\u0018\u00010\b2\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u000bH\u0007J\u0014\u0010\f\u001a\u0004\u0018\u00010\b2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0007J\u0014\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00050\u0004H\u0007¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/profile_ui/utils/AvatarUtils;", "", "()V", "avatarFromUiAvatar", "Lcom/google/common/base/Function;", "Lcom/disney/wdpro/profile_ui/model/adapter_items/UiAvatar;", "Lcom/disney/wdpro/service/model/Avatar;", "findAvatar", "", "avatarId", "avatars", "", "splitAvatarId", "uiAvatarFromAvatar", "profile-ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAvatarUtils.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AvatarUtils.kt\ncom/disney/wdpro/profile_ui/utils/AvatarUtils\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,52:1\n223#2,2:53\n*S KotlinDebug\n*F\n+ 1 AvatarUtils.kt\ncom/disney/wdpro/profile_ui/utils/AvatarUtils\n*L\n23#1:53,2\n*E\n"})
public final class AvatarUtils {
    public static final AvatarUtils INSTANCE = new AvatarUtils();

    @JvmStatic
    public static final Function<UiAvatar, Avatar> avatarFromUiAvatar() {
        return new Function() { // from class: com.disney.wdpro.profile_ui.utils.AvatarUtils$$ExternalSyntheticLambda1
            @Override // com.google.common.base.Function
            public final Object apply(Object obj) {
                return AvatarUtils.avatarFromUiAvatar$lambda$2((UiAvatar) obj);
            }
        };
    }

    @JvmStatic
    public static final Function<Avatar, UiAvatar> uiAvatarFromAvatar() {
        return new Function() { // from class: com.disney.wdpro.profile_ui.utils.AvatarUtils$$ExternalSyntheticLambda0
            @Override // com.google.common.base.Function
            public final Object apply(Object obj) {
                return AvatarUtils.uiAvatarFromAvatar$lambda$1((Avatar) obj);
            }
        };
    }

    private AvatarUtils() {
    }

    @JvmStatic
    public static final String findAvatar(String avatarId, List<Avatar> avatars) {
        if (avatars == null) {
            return null;
        }
        for (Avatar avatar : avatars) {
            if (Intrinsics.areEqual(splitAvatarId(avatar.getId()), avatarId)) {
                if (avatar != null) {
                    return avatar.getImageAvatar();
                }
                return null;
            }
        }
        throw new NoSuchElementException("Collection contains no element matching the predicate.");
    }

    @JvmStatic
    public static final String splitAvatarId(String avatarId) {
        if (avatarId != null && StringsKt.contains$default((CharSequence) avatarId, (CharSequence) Constants.SEMICOLON, false, 2, (Object) null)) {
            String strSubstring = avatarId.substring(0, StringsKt.indexOf$default((CharSequence) avatarId, Constants.SEMICOLON, 0, false, 6, (Object) null));
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            return strSubstring;
        }
        return avatarId;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final UiAvatar uiAvatarFromAvatar$lambda$1(Avatar avatar) {
        return new UiAvatar(avatar != null ? avatar.getId() : null, avatar != null ? avatar.getName() : null, avatar != null ? avatar.getMedia() : null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Avatar avatarFromUiAvatar$lambda$2(UiAvatar uiAvatar) {
        return new Avatar(uiAvatar != null ? uiAvatar.getId() : null, uiAvatar != null ? uiAvatar.getName() : null, uiAvatar != null ? uiAvatar.getMedia() : null);
    }
}
