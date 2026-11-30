package com.disney.wdpro.profile_ui.utils;

import com.disney.wdpro.profile_ui.model.adapter_items.UiAvatar;
import com.disney.wdpro.service.model.Avatar;
import java.util.List;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J+\u0010\t\u001a\u0004\u0018\u00010\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006H\u0007¢\u0006\u0004\b\t\u0010\nJ\u001b\u0010\u000b\u001a\u0004\u0018\u00010\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0007¢\u0006\u0004\b\u000b\u0010\fJ\u001b\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u000e0\rH\u0007¢\u0006\u0004\b\u000f\u0010\u0010J\u001b\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00070\rH\u0007¢\u0006\u0004\b\u0011\u0010\u0010¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/profile_ui/utils/AvatarUtils;", "", "<init>", "()V", "", "avatarId", "", "Lcom/disney/wdpro/service/model/Avatar;", "avatars", "findAvatar", "(Ljava/lang/String;Ljava/util/List;)Ljava/lang/String;", "splitAvatarId", "(Ljava/lang/String;)Ljava/lang/String;", "Lcom/google/common/base/k;", "Lcom/disney/wdpro/profile_ui/model/adapter_items/UiAvatar;", "uiAvatarFromAvatar", "()Lcom/google/common/base/k;", "avatarFromUiAvatar", "profile-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAvatarUtils.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AvatarUtils.kt\ncom/disney/wdpro/profile_ui/utils/AvatarUtils\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,52:1\n230#2,2:53\n*S KotlinDebug\n*F\n+ 1 AvatarUtils.kt\ncom/disney/wdpro/profile_ui/utils/AvatarUtils\n*L\n23#1:53,2\n*E\n"})
public final class AvatarUtils {

    @NotNull
    public static final AvatarUtils INSTANCE = new AvatarUtils();

    private AvatarUtils() {
    }

    @JvmStatic
    @NotNull
    public static final com.google.common.base.k<UiAvatar, Avatar> avatarFromUiAvatar() {
        return new com.google.common.base.k() { // from class: com.disney.wdpro.profile_ui.utils.b
            public final Object apply(Object obj) {
                return AvatarUtils.avatarFromUiAvatar$lambda$0((UiAvatar) obj);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Avatar avatarFromUiAvatar$lambda$0(UiAvatar uiAvatar) {
        return new Avatar(uiAvatar != null ? uiAvatar.getId() : null, uiAvatar != null ? uiAvatar.getName() : null, uiAvatar != null ? uiAvatar.getMedia() : null);
    }

    @JvmStatic
    @Nullable
    public static final String findAvatar(@Nullable String avatarId, @Nullable List<Avatar> avatars) {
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
    @Nullable
    public static final String splitAvatarId(@Nullable String avatarId) {
        if (avatarId != null && StringsKt.contains$default(avatarId, ";", false, 2, (Object) null)) {
            String strSubstring = avatarId.substring(0, StringsKt.indexOf$default(avatarId, ";", 0, false, 6, (Object) null));
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            return strSubstring;
        }
        return avatarId;
    }

    @JvmStatic
    @NotNull
    public static final com.google.common.base.k<Avatar, UiAvatar> uiAvatarFromAvatar() {
        return new com.google.common.base.k() { // from class: com.disney.wdpro.profile_ui.utils.a
            public final Object apply(Object obj) {
                return AvatarUtils.uiAvatarFromAvatar$lambda$0((Avatar) obj);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final UiAvatar uiAvatarFromAvatar$lambda$0(Avatar avatar) {
        return new UiAvatar(avatar != null ? avatar.getId() : null, avatar != null ? avatar.getName() : null, avatar != null ? avatar.getMedia() : null);
    }
}
