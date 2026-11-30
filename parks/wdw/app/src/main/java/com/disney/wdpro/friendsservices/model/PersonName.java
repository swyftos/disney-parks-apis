package com.disney.wdpro.friendsservices.model;

import com.disney.wdpro.family_and_friends_ui.ui.view.AlertDialogFragment;
import com.google.common.base.p;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u001a\b\u0016\u0018\u00002\u00020\u0001BK\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\t\u0010\nR\u001c\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u0004\u0010\u000bR\"\u0010\u0005\u001a\u00020\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\f\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001c\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u0006\u0010\u000bR\"\u0010\u0007\u001a\u00020\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\f\u001a\u0004\b\u0011\u0010\u000e\"\u0004\b\u0012\u0010\u0010R\u001c\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\b\u0010\u000bR(\u0010\u0016\u001a\u0004\u0018\u00010\u00032\b\u0010\u0013\u001a\u0004\u0018\u00010\u00038F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0014\u0010\u000e\"\u0004\b\u0015\u0010\u0010R(\u0010\u0019\u001a\u0004\u0018\u00010\u00032\b\u0010\u0013\u001a\u0004\u0018\u00010\u00038F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0017\u0010\u000e\"\u0004\b\u0018\u0010\u0010R(\u0010\u001c\u001a\u0004\u0018\u00010\u00032\b\u0010\u0013\u001a\u0004\u0018\u00010\u00038F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u001a\u0010\u000e\"\u0004\b\u001b\u0010\u0010¨\u0006\u001d"}, d2 = {"Lcom/disney/wdpro/friendsservices/model/PersonName;", "Ljava/io/Serializable;", "Lcom/google/common/base/p;", "", "titleOptional", "firstName", "middleNameOptional", "lastName", "suffixOptional", "<init>", "(Lcom/google/common/base/p;Ljava/lang/String;Lcom/google/common/base/p;Ljava/lang/String;Lcom/google/common/base/p;)V", "Lcom/google/common/base/p;", "Ljava/lang/String;", "getFirstName", "()Ljava/lang/String;", "setFirstName", "(Ljava/lang/String;)V", "getLastName", "setLastName", "value", "getTitle", "setTitle", AlertDialogFragment.TITLE, "getMiddleName", "setMiddleName", "middleName", "getSuffix", "setSuffix", "suffix", "friends-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public class PersonName implements Serializable {

    @NotNull
    private String firstName;

    @NotNull
    private String lastName;

    @SerializedName("middleName")
    @NotNull
    private p<String> middleNameOptional;

    @SerializedName("suffix")
    @NotNull
    private p<String> suffixOptional;

    @SerializedName(AlertDialogFragment.TITLE)
    @NotNull
    private p<String> titleOptional;

    public PersonName() {
        this(null, null, null, null, null, 31, null);
    }

    @NotNull
    public final String getFirstName() {
        return this.firstName;
    }

    @NotNull
    public final String getLastName() {
        return this.lastName;
    }

    @Nullable
    public final String getMiddleName() {
        return (String) this.middleNameOptional.h();
    }

    @Nullable
    public final String getSuffix() {
        return (String) this.suffixOptional.h();
    }

    @Nullable
    public final String getTitle() {
        return (String) this.titleOptional.h();
    }

    public final void setFirstName(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.firstName = str;
    }

    public final void setLastName(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.lastName = str;
    }

    public final void setMiddleName(@Nullable String str) {
        p<String> pVarA = (str == null || str.length() == 0) ? p.a() : p.e(str);
        Intrinsics.checkNotNull(pVarA);
        this.middleNameOptional = pVarA;
    }

    public final void setSuffix(@Nullable String str) {
        p<String> pVarA = (str == null || str.length() == 0) ? p.a() : p.e(str);
        Intrinsics.checkNotNull(pVarA);
        this.suffixOptional = pVarA;
    }

    public final void setTitle(@Nullable String str) {
        p<String> pVarA = (str == null || str.length() == 0) ? p.a() : p.e(str);
        Intrinsics.checkNotNull(pVarA);
        this.titleOptional = pVarA;
    }

    public PersonName(@NotNull p<String> pVar, @NotNull String str, @NotNull p<String> pVar2, @NotNull String str2, @NotNull p<String> pVar3) {
        Intrinsics.checkNotNullParameter(pVar, "titleOptional");
        Intrinsics.checkNotNullParameter(str, "firstName");
        Intrinsics.checkNotNullParameter(pVar2, "middleNameOptional");
        Intrinsics.checkNotNullParameter(str2, "lastName");
        Intrinsics.checkNotNullParameter(pVar3, "suffixOptional");
        this.titleOptional = pVar;
        this.firstName = str;
        this.middleNameOptional = pVar2;
        this.lastName = str2;
        this.suffixOptional = pVar3;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ PersonName(p pVar, String str, p pVar2, String str2, p pVar3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 1) != 0) {
            pVar = p.a();
            Intrinsics.checkNotNullExpressionValue(pVar, "absent(...)");
        }
        str = (i & 2) != 0 ? "" : str;
        if ((i & 4) != 0) {
            pVar2 = p.a();
            Intrinsics.checkNotNullExpressionValue(pVar2, "absent(...)");
        }
        str2 = (i & 8) != 0 ? "" : str2;
        if ((i & 16) != 0) {
            pVar3 = p.a();
            Intrinsics.checkNotNullExpressionValue(pVar3, "absent(...)");
        }
        p pVar4 = pVar3;
        this(pVar, str, pVar2, str2, pVar4);
    }
}
