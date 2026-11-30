package com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.model;

import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import com.sensorsdata.sf.ui.view.UIProperty;
import java.util.Date;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0005\b\t\n\u000b\fB\u0011\b\u0004\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u0082\u0001\u0005\r\u000e\u000f\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/dlr/fastpass_lib/shdr_standByPass/model/SHDRChooseAnExperienceItem;", "", "id", "", "<init>", "(Ljava/lang/String;)V", "getId", "()Ljava/lang/String;", "EditGroupAndChangeCategory", "NormalCard", "NotAvailableCard", "GoToDpa", "Loading", "Lcom/disney/wdpro/dlr/fastpass_lib/shdr_standByPass/model/SHDRChooseAnExperienceItem$EditGroupAndChangeCategory;", "Lcom/disney/wdpro/dlr/fastpass_lib/shdr_standByPass/model/SHDRChooseAnExperienceItem$GoToDpa;", "Lcom/disney/wdpro/dlr/fastpass_lib/shdr_standByPass/model/SHDRChooseAnExperienceItem$Loading;", "Lcom/disney/wdpro/dlr/fastpass_lib/shdr_standByPass/model/SHDRChooseAnExperienceItem$NormalCard;", "Lcom/disney/wdpro/dlr/fastpass_lib/shdr_standByPass/model/SHDRChooseAnExperienceItem$NotAvailableCard;", "dlr-fastpass-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class SHDRChooseAnExperienceItem {
    private final String id;

    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0019\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BQ\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b\u0012\u0006\u0010\u000b\u001a\u00020\u0003\u0012\u0006\u0010\f\u001a\u00020\u0003\u0012\u0006\u0010\r\u001a\u00020\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\u000f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\t0\bHÆ\u0003J\u000f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\t0\bHÆ\u0003J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\t\u0010 \u001a\u00020\u0003HÆ\u0003Ja\u0010!\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\b\b\u0002\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\u00032\b\b\u0002\u0010\r\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\"\u001a\u00020#2\b\u0010$\u001a\u0004\u0018\u00010%HÖ\u0003J\t\u0010&\u001a\u00020'HÖ\u0001J\t\u0010(\u001a\u00020\u0003HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0015R\u0011\u0010\u000b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0011R\u0011\u0010\f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0011R\u0011\u0010\r\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0011¨\u0006)"}, d2 = {"Lcom/disney/wdpro/dlr/fastpass_lib/shdr_standByPass/model/SHDRChooseAnExperienceItem$EditGroupAndChangeCategory;", "Lcom/disney/wdpro/dlr/fastpass_lib/shdr_standByPass/model/SHDRChooseAnExperienceItem;", "id", "", "guests", "", "Lcom/disney/wdpro/dlr/fastpass_lib/shdr_standByPass/model/SHDRGuestInfo;", "onClickEditGroup", "Lkotlin/Function0;", "", "onClickChangeCategory", "guestsNumberText", "changeCategoryText", "editGroupText", "<init>", "(Ljava/lang/String;Ljava/util/List;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getId", "()Ljava/lang/String;", "getGuests", "()Ljava/util/List;", "getOnClickEditGroup", "()Lkotlin/jvm/functions/Function0;", "getOnClickChangeCategory", "getGuestsNumberText", "getChangeCategoryText", "getEditGroupText", "component1", "component2", "component3", "component4", "component5", "component6", "component7", UIProperty.action_type_copy, "equals", "", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "", "hashCode", "", "toString", "dlr-fastpass-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class EditGroupAndChangeCategory extends SHDRChooseAnExperienceItem {
        private final String changeCategoryText;
        private final String editGroupText;
        private final List<SHDRGuestInfo> guests;
        private final String guestsNumberText;
        private final String id;
        private final Function0 onClickChangeCategory;
        private final Function0 onClickEditGroup;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public EditGroupAndChangeCategory(String id, List<SHDRGuestInfo> guests, Function0 onClickEditGroup, Function0 onClickChangeCategory, String guestsNumberText, String changeCategoryText, String editGroupText) {
            super(id, null);
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(guests, "guests");
            Intrinsics.checkNotNullParameter(onClickEditGroup, "onClickEditGroup");
            Intrinsics.checkNotNullParameter(onClickChangeCategory, "onClickChangeCategory");
            Intrinsics.checkNotNullParameter(guestsNumberText, "guestsNumberText");
            Intrinsics.checkNotNullParameter(changeCategoryText, "changeCategoryText");
            Intrinsics.checkNotNullParameter(editGroupText, "editGroupText");
            this.id = id;
            this.guests = guests;
            this.onClickEditGroup = onClickEditGroup;
            this.onClickChangeCategory = onClickChangeCategory;
            this.guestsNumberText = guestsNumberText;
            this.changeCategoryText = changeCategoryText;
            this.editGroupText = editGroupText;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ EditGroupAndChangeCategory copy$default(EditGroupAndChangeCategory editGroupAndChangeCategory, String str, List list, Function0 function0, Function0 function1, String str2, String str3, String str4, int i, Object obj) {
            if ((i & 1) != 0) {
                str = editGroupAndChangeCategory.id;
            }
            if ((i & 2) != 0) {
                list = editGroupAndChangeCategory.guests;
            }
            if ((i & 4) != 0) {
                function0 = editGroupAndChangeCategory.onClickEditGroup;
            }
            if ((i & 8) != 0) {
                function1 = editGroupAndChangeCategory.onClickChangeCategory;
            }
            if ((i & 16) != 0) {
                str2 = editGroupAndChangeCategory.guestsNumberText;
            }
            if ((i & 32) != 0) {
                str3 = editGroupAndChangeCategory.changeCategoryText;
            }
            if ((i & 64) != 0) {
                str4 = editGroupAndChangeCategory.editGroupText;
            }
            String str5 = str3;
            String str6 = str4;
            String str7 = str2;
            Function0 function2 = function0;
            return editGroupAndChangeCategory.copy(str, list, function2, function1, str7, str5, str6);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getId() {
            return this.id;
        }

        public final List<SHDRGuestInfo> component2() {
            return this.guests;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final Function0 getOnClickEditGroup() {
            return this.onClickEditGroup;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final Function0 getOnClickChangeCategory() {
            return this.onClickChangeCategory;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final String getGuestsNumberText() {
            return this.guestsNumberText;
        }

        /* JADX INFO: renamed from: component6, reason: from getter */
        public final String getChangeCategoryText() {
            return this.changeCategoryText;
        }

        /* JADX INFO: renamed from: component7, reason: from getter */
        public final String getEditGroupText() {
            return this.editGroupText;
        }

        public final EditGroupAndChangeCategory copy(String id, List<SHDRGuestInfo> guests, Function0 onClickEditGroup, Function0 onClickChangeCategory, String guestsNumberText, String changeCategoryText, String editGroupText) {
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(guests, "guests");
            Intrinsics.checkNotNullParameter(onClickEditGroup, "onClickEditGroup");
            Intrinsics.checkNotNullParameter(onClickChangeCategory, "onClickChangeCategory");
            Intrinsics.checkNotNullParameter(guestsNumberText, "guestsNumberText");
            Intrinsics.checkNotNullParameter(changeCategoryText, "changeCategoryText");
            Intrinsics.checkNotNullParameter(editGroupText, "editGroupText");
            return new EditGroupAndChangeCategory(id, guests, onClickEditGroup, onClickChangeCategory, guestsNumberText, changeCategoryText, editGroupText);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof EditGroupAndChangeCategory)) {
                return false;
            }
            EditGroupAndChangeCategory editGroupAndChangeCategory = (EditGroupAndChangeCategory) other;
            return Intrinsics.areEqual(this.id, editGroupAndChangeCategory.id) && Intrinsics.areEqual(this.guests, editGroupAndChangeCategory.guests) && Intrinsics.areEqual(this.onClickEditGroup, editGroupAndChangeCategory.onClickEditGroup) && Intrinsics.areEqual(this.onClickChangeCategory, editGroupAndChangeCategory.onClickChangeCategory) && Intrinsics.areEqual(this.guestsNumberText, editGroupAndChangeCategory.guestsNumberText) && Intrinsics.areEqual(this.changeCategoryText, editGroupAndChangeCategory.changeCategoryText) && Intrinsics.areEqual(this.editGroupText, editGroupAndChangeCategory.editGroupText);
        }

        public final String getChangeCategoryText() {
            return this.changeCategoryText;
        }

        public final String getEditGroupText() {
            return this.editGroupText;
        }

        public final List<SHDRGuestInfo> getGuests() {
            return this.guests;
        }

        public final String getGuestsNumberText() {
            return this.guestsNumberText;
        }

        @Override // com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.model.SHDRChooseAnExperienceItem
        public String getId() {
            return this.id;
        }

        public final Function0 getOnClickChangeCategory() {
            return this.onClickChangeCategory;
        }

        public final Function0 getOnClickEditGroup() {
            return this.onClickEditGroup;
        }

        public int hashCode() {
            return (((((((((((this.id.hashCode() * 31) + this.guests.hashCode()) * 31) + this.onClickEditGroup.hashCode()) * 31) + this.onClickChangeCategory.hashCode()) * 31) + this.guestsNumberText.hashCode()) * 31) + this.changeCategoryText.hashCode()) * 31) + this.editGroupText.hashCode();
        }

        public String toString() {
            return "EditGroupAndChangeCategory(id=" + this.id + ", guests=" + this.guests + ", onClickEditGroup=" + this.onClickEditGroup + ", onClickChangeCategory=" + this.onClickChangeCategory + ", guestsNumberText=" + this.guestsNumberText + ", changeCategoryText=" + this.changeCategoryText + ", editGroupText=" + this.editGroupText + ")";
        }
    }

    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J7\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019HÖ\u0003J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001J\t\u0010\u001c\u001a\u00020\u0003HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\fR\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\f¨\u0006\u001d"}, d2 = {"Lcom/disney/wdpro/dlr/fastpass_lib/shdr_standByPass/model/SHDRChooseAnExperienceItem$GoToDpa;", "Lcom/disney/wdpro/dlr/fastpass_lib/shdr_standByPass/model/SHDRChooseAnExperienceItem;", "id", "", "onClickGoDpa", "Lkotlin/Function0;", "", "titleText", "contentText", "<init>", "(Ljava/lang/String;Lkotlin/jvm/functions/Function0;Ljava/lang/String;Ljava/lang/String;)V", "getId", "()Ljava/lang/String;", "getOnClickGoDpa", "()Lkotlin/jvm/functions/Function0;", "getTitleText", "getContentText", "component1", "component2", "component3", "component4", UIProperty.action_type_copy, "equals", "", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "", "hashCode", "", "toString", "dlr-fastpass-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class GoToDpa extends SHDRChooseAnExperienceItem {
        private final String contentText;
        private final String id;
        private final Function0 onClickGoDpa;
        private final String titleText;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public GoToDpa(String id, Function0 onClickGoDpa, String titleText, String contentText) {
            super(id, null);
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(onClickGoDpa, "onClickGoDpa");
            Intrinsics.checkNotNullParameter(titleText, "titleText");
            Intrinsics.checkNotNullParameter(contentText, "contentText");
            this.id = id;
            this.onClickGoDpa = onClickGoDpa;
            this.titleText = titleText;
            this.contentText = contentText;
        }

        public static /* synthetic */ GoToDpa copy$default(GoToDpa goToDpa, String str, Function0 function0, String str2, String str3, int i, Object obj) {
            if ((i & 1) != 0) {
                str = goToDpa.id;
            }
            if ((i & 2) != 0) {
                function0 = goToDpa.onClickGoDpa;
            }
            if ((i & 4) != 0) {
                str2 = goToDpa.titleText;
            }
            if ((i & 8) != 0) {
                str3 = goToDpa.contentText;
            }
            return goToDpa.copy(str, function0, str2, str3);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getId() {
            return this.id;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final Function0 getOnClickGoDpa() {
            return this.onClickGoDpa;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getTitleText() {
            return this.titleText;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getContentText() {
            return this.contentText;
        }

        public final GoToDpa copy(String id, Function0 onClickGoDpa, String titleText, String contentText) {
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(onClickGoDpa, "onClickGoDpa");
            Intrinsics.checkNotNullParameter(titleText, "titleText");
            Intrinsics.checkNotNullParameter(contentText, "contentText");
            return new GoToDpa(id, onClickGoDpa, titleText, contentText);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof GoToDpa)) {
                return false;
            }
            GoToDpa goToDpa = (GoToDpa) other;
            return Intrinsics.areEqual(this.id, goToDpa.id) && Intrinsics.areEqual(this.onClickGoDpa, goToDpa.onClickGoDpa) && Intrinsics.areEqual(this.titleText, goToDpa.titleText) && Intrinsics.areEqual(this.contentText, goToDpa.contentText);
        }

        public final String getContentText() {
            return this.contentText;
        }

        @Override // com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.model.SHDRChooseAnExperienceItem
        public String getId() {
            return this.id;
        }

        public final Function0 getOnClickGoDpa() {
            return this.onClickGoDpa;
        }

        public final String getTitleText() {
            return this.titleText;
        }

        public int hashCode() {
            return (((((this.id.hashCode() * 31) + this.onClickGoDpa.hashCode()) * 31) + this.titleText.hashCode()) * 31) + this.contentText.hashCode();
        }

        public String toString() {
            return "GoToDpa(id=" + this.id + ", onClickGoDpa=" + this.onClickGoDpa + ", titleText=" + this.titleText + ", contentText=" + this.contentText + ")";
        }
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/dlr/fastpass_lib/shdr_standByPass/model/SHDRChooseAnExperienceItem$Loading;", "Lcom/disney/wdpro/dlr/fastpass_lib/shdr_standByPass/model/SHDRChooseAnExperienceItem;", "id", "", "<init>", "(Ljava/lang/String;)V", "getId", "()Ljava/lang/String;", "component1", UIProperty.action_type_copy, "equals", "", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "", "hashCode", "", "toString", "dlr-fastpass-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class Loading extends SHDRChooseAnExperienceItem {
        private final String id;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Loading(String id) {
            super(id, null);
            Intrinsics.checkNotNullParameter(id, "id");
            this.id = id;
        }

        public static /* synthetic */ Loading copy$default(Loading loading, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = loading.id;
            }
            return loading.copy(str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getId() {
            return this.id;
        }

        public final Loading copy(String id) {
            Intrinsics.checkNotNullParameter(id, "id");
            return new Loading(id);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Loading) && Intrinsics.areEqual(this.id, ((Loading) other).id);
        }

        @Override // com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.model.SHDRChooseAnExperienceItem
        public String getId() {
            return this.id;
        }

        public int hashCode() {
            return this.id.hashCode();
        }

        public String toString() {
            return "Loading(id=" + this.id + ")";
        }
    }

    @Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u001f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001Bw\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n\u0012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r\u0012\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r\u0012\u0006\u0010\u0010\u001a\u00020\u0011\u0012\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0014J\t\u0010$\u001a\u00020\u0003HÆ\u0003J\t\u0010%\u001a\u00020\u0003HÆ\u0003J\u000b\u0010&\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010'\u001a\u00020\u0003HÆ\u0003J\u000b\u0010(\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010)\u001a\u00020\u0003HÆ\u0003J\u0011\u0010*\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\nHÆ\u0003J\u000f\u0010+\u001a\b\u0012\u0004\u0012\u00020\u000e0\rHÆ\u0003J\u000f\u0010,\u001a\b\u0012\u0004\u0012\u00020\u000e0\rHÆ\u0003J\t\u0010-\u001a\u00020\u0011HÆ\u0003J\t\u0010.\u001a\u00020\u0011HÆ\u0003J\u008f\u0001\u0010/\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n2\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\u000e\b\u0002\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\b\b\u0002\u0010\u0010\u001a\u00020\u00112\b\b\u0002\u0010\u0012\u001a\u00020\u0011HÆ\u0001J\u0013\u00100\u001a\u0002012\b\u00102\u001a\u0004\u0018\u000103HÖ\u0003J\t\u00104\u001a\u000205HÖ\u0001J\t\u00106\u001a\u00020\u0003HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0016R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0016R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0016R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0016R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0016R\u0019\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0017\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0017\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u001fR\u0011\u0010\u0010\u001a\u00020\u0011¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u0011\u0010\u0012\u001a\u00020\u0011¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\"¨\u00067"}, d2 = {"Lcom/disney/wdpro/dlr/fastpass_lib/shdr_standByPass/model/SHDRChooseAnExperienceItem$NormalCard;", "Lcom/disney/wdpro/dlr/fastpass_lib/shdr_standByPass/model/SHDRChooseAnExperienceItem;", "id", "", "offerId", "imageUrl", "name", UIProperty.height, "timeWindow", "conflicts", "", "Lcom/disney/wdpro/dlr/fastpass_lib/shdr_standByPass/model/SHDRGuestInfo;", "onClickLockOffer", "Lkotlin/Function0;", "", "onClickItem", "startDateTime", "Ljava/util/Date;", "endDateTime", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Ljava/util/Date;Ljava/util/Date;)V", "getId", "()Ljava/lang/String;", "getOfferId", "getImageUrl", "getName", "getHeight", "getTimeWindow", "getConflicts", "()Ljava/util/List;", "getOnClickLockOffer", "()Lkotlin/jvm/functions/Function0;", "getOnClickItem", "getStartDateTime", "()Ljava/util/Date;", "getEndDateTime", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", UIProperty.action_type_copy, "equals", "", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "", "hashCode", "", "toString", "dlr-fastpass-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class NormalCard extends SHDRChooseAnExperienceItem {
        private final List<SHDRGuestInfo> conflicts;
        private final Date endDateTime;
        private final String height;
        private final String id;
        private final String imageUrl;
        private final String name;
        private final String offerId;
        private final Function0 onClickItem;
        private final Function0 onClickLockOffer;
        private final Date startDateTime;
        private final String timeWindow;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public NormalCard(String id, String offerId, String str, String name, String str2, String timeWindow, List<SHDRGuestInfo> list, Function0 onClickLockOffer, Function0 onClickItem, Date startDateTime, Date endDateTime) {
            super(id, null);
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(offerId, "offerId");
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(timeWindow, "timeWindow");
            Intrinsics.checkNotNullParameter(onClickLockOffer, "onClickLockOffer");
            Intrinsics.checkNotNullParameter(onClickItem, "onClickItem");
            Intrinsics.checkNotNullParameter(startDateTime, "startDateTime");
            Intrinsics.checkNotNullParameter(endDateTime, "endDateTime");
            this.id = id;
            this.offerId = offerId;
            this.imageUrl = str;
            this.name = name;
            this.height = str2;
            this.timeWindow = timeWindow;
            this.conflicts = list;
            this.onClickLockOffer = onClickLockOffer;
            this.onClickItem = onClickItem;
            this.startDateTime = startDateTime;
            this.endDateTime = endDateTime;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ NormalCard copy$default(NormalCard normalCard, String str, String str2, String str3, String str4, String str5, String str6, List list, Function0 function0, Function0 function1, Date date, Date date2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = normalCard.id;
            }
            if ((i & 2) != 0) {
                str2 = normalCard.offerId;
            }
            if ((i & 4) != 0) {
                str3 = normalCard.imageUrl;
            }
            if ((i & 8) != 0) {
                str4 = normalCard.name;
            }
            if ((i & 16) != 0) {
                str5 = normalCard.height;
            }
            if ((i & 32) != 0) {
                str6 = normalCard.timeWindow;
            }
            if ((i & 64) != 0) {
                list = normalCard.conflicts;
            }
            if ((i & 128) != 0) {
                function0 = normalCard.onClickLockOffer;
            }
            if ((i & 256) != 0) {
                function1 = normalCard.onClickItem;
            }
            if ((i & 512) != 0) {
                date = normalCard.startDateTime;
            }
            if ((i & 1024) != 0) {
                date2 = normalCard.endDateTime;
            }
            Date date3 = date;
            Date date4 = date2;
            Function0 function2 = function0;
            Function0 function3 = function1;
            String str7 = str6;
            List list2 = list;
            String str8 = str5;
            String str9 = str3;
            return normalCard.copy(str, str2, str9, str4, str8, str7, list2, function2, function3, date3, date4);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getId() {
            return this.id;
        }

        /* JADX INFO: renamed from: component10, reason: from getter */
        public final Date getStartDateTime() {
            return this.startDateTime;
        }

        /* JADX INFO: renamed from: component11, reason: from getter */
        public final Date getEndDateTime() {
            return this.endDateTime;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getOfferId() {
            return this.offerId;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getImageUrl() {
            return this.imageUrl;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getName() {
            return this.name;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final String getHeight() {
            return this.height;
        }

        /* JADX INFO: renamed from: component6, reason: from getter */
        public final String getTimeWindow() {
            return this.timeWindow;
        }

        public final List<SHDRGuestInfo> component7() {
            return this.conflicts;
        }

        /* JADX INFO: renamed from: component8, reason: from getter */
        public final Function0 getOnClickLockOffer() {
            return this.onClickLockOffer;
        }

        /* JADX INFO: renamed from: component9, reason: from getter */
        public final Function0 getOnClickItem() {
            return this.onClickItem;
        }

        public final NormalCard copy(String id, String offerId, String imageUrl, String name, String height, String timeWindow, List<SHDRGuestInfo> conflicts, Function0 onClickLockOffer, Function0 onClickItem, Date startDateTime, Date endDateTime) {
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(offerId, "offerId");
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(timeWindow, "timeWindow");
            Intrinsics.checkNotNullParameter(onClickLockOffer, "onClickLockOffer");
            Intrinsics.checkNotNullParameter(onClickItem, "onClickItem");
            Intrinsics.checkNotNullParameter(startDateTime, "startDateTime");
            Intrinsics.checkNotNullParameter(endDateTime, "endDateTime");
            return new NormalCard(id, offerId, imageUrl, name, height, timeWindow, conflicts, onClickLockOffer, onClickItem, startDateTime, endDateTime);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof NormalCard)) {
                return false;
            }
            NormalCard normalCard = (NormalCard) other;
            return Intrinsics.areEqual(this.id, normalCard.id) && Intrinsics.areEqual(this.offerId, normalCard.offerId) && Intrinsics.areEqual(this.imageUrl, normalCard.imageUrl) && Intrinsics.areEqual(this.name, normalCard.name) && Intrinsics.areEqual(this.height, normalCard.height) && Intrinsics.areEqual(this.timeWindow, normalCard.timeWindow) && Intrinsics.areEqual(this.conflicts, normalCard.conflicts) && Intrinsics.areEqual(this.onClickLockOffer, normalCard.onClickLockOffer) && Intrinsics.areEqual(this.onClickItem, normalCard.onClickItem) && Intrinsics.areEqual(this.startDateTime, normalCard.startDateTime) && Intrinsics.areEqual(this.endDateTime, normalCard.endDateTime);
        }

        public final List<SHDRGuestInfo> getConflicts() {
            return this.conflicts;
        }

        public final Date getEndDateTime() {
            return this.endDateTime;
        }

        public final String getHeight() {
            return this.height;
        }

        @Override // com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.model.SHDRChooseAnExperienceItem
        public String getId() {
            return this.id;
        }

        public final String getImageUrl() {
            return this.imageUrl;
        }

        public final String getName() {
            return this.name;
        }

        public final String getOfferId() {
            return this.offerId;
        }

        public final Function0 getOnClickItem() {
            return this.onClickItem;
        }

        public final Function0 getOnClickLockOffer() {
            return this.onClickLockOffer;
        }

        public final Date getStartDateTime() {
            return this.startDateTime;
        }

        public final String getTimeWindow() {
            return this.timeWindow;
        }

        public int hashCode() {
            int iHashCode = ((this.id.hashCode() * 31) + this.offerId.hashCode()) * 31;
            String str = this.imageUrl;
            int iHashCode2 = (((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.name.hashCode()) * 31;
            String str2 = this.height;
            int iHashCode3 = (((iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31) + this.timeWindow.hashCode()) * 31;
            List<SHDRGuestInfo> list = this.conflicts;
            return ((((((((iHashCode3 + (list != null ? list.hashCode() : 0)) * 31) + this.onClickLockOffer.hashCode()) * 31) + this.onClickItem.hashCode()) * 31) + this.startDateTime.hashCode()) * 31) + this.endDateTime.hashCode();
        }

        public String toString() {
            return "NormalCard(id=" + this.id + ", offerId=" + this.offerId + ", imageUrl=" + this.imageUrl + ", name=" + this.name + ", height=" + this.height + ", timeWindow=" + this.timeWindow + ", conflicts=" + this.conflicts + ", onClickLockOffer=" + this.onClickLockOffer + ", onClickItem=" + this.onClickItem + ", startDateTime=" + this.startDateTime + ", endDateTime=" + this.endDateTime + ")";
        }
    }

    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BA\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b\u0012\u0006\u0010\n\u001a\u00020\u0003¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\t0\bHÆ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003JO\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b2\b\b\u0002\u0010\n\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001fHÖ\u0003J\t\u0010 \u001a\u00020!HÖ\u0001J\t\u0010\"\u001a\u00020\u0003HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000eR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000eR\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u000e¨\u0006#"}, d2 = {"Lcom/disney/wdpro/dlr/fastpass_lib/shdr_standByPass/model/SHDRChooseAnExperienceItem$NotAvailableCard;", "Lcom/disney/wdpro/dlr/fastpass_lib/shdr_standByPass/model/SHDRChooseAnExperienceItem;", "id", "", "imageUrl", "name", UIProperty.height, "onClickItem", "Lkotlin/Function0;", "", "notAvailableNoticeText", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Ljava/lang/String;)V", "getId", "()Ljava/lang/String;", "getImageUrl", "getName", "getHeight", "getOnClickItem", "()Lkotlin/jvm/functions/Function0;", "getNotAvailableNoticeText", "component1", "component2", "component3", "component4", "component5", "component6", UIProperty.action_type_copy, "equals", "", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "", "hashCode", "", "toString", "dlr-fastpass-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class NotAvailableCard extends SHDRChooseAnExperienceItem {
        private final String height;
        private final String id;
        private final String imageUrl;
        private final String name;
        private final String notAvailableNoticeText;
        private final Function0 onClickItem;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public NotAvailableCard(String id, String str, String name, String str2, Function0 onClickItem, String notAvailableNoticeText) {
            super(id, null);
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(onClickItem, "onClickItem");
            Intrinsics.checkNotNullParameter(notAvailableNoticeText, "notAvailableNoticeText");
            this.id = id;
            this.imageUrl = str;
            this.name = name;
            this.height = str2;
            this.onClickItem = onClickItem;
            this.notAvailableNoticeText = notAvailableNoticeText;
        }

        public static /* synthetic */ NotAvailableCard copy$default(NotAvailableCard notAvailableCard, String str, String str2, String str3, String str4, Function0 function0, String str5, int i, Object obj) {
            if ((i & 1) != 0) {
                str = notAvailableCard.id;
            }
            if ((i & 2) != 0) {
                str2 = notAvailableCard.imageUrl;
            }
            if ((i & 4) != 0) {
                str3 = notAvailableCard.name;
            }
            if ((i & 8) != 0) {
                str4 = notAvailableCard.height;
            }
            if ((i & 16) != 0) {
                function0 = notAvailableCard.onClickItem;
            }
            if ((i & 32) != 0) {
                str5 = notAvailableCard.notAvailableNoticeText;
            }
            Function0 function1 = function0;
            String str6 = str5;
            return notAvailableCard.copy(str, str2, str3, str4, function1, str6);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getId() {
            return this.id;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getImageUrl() {
            return this.imageUrl;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getName() {
            return this.name;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getHeight() {
            return this.height;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final Function0 getOnClickItem() {
            return this.onClickItem;
        }

        /* JADX INFO: renamed from: component6, reason: from getter */
        public final String getNotAvailableNoticeText() {
            return this.notAvailableNoticeText;
        }

        public final NotAvailableCard copy(String id, String imageUrl, String name, String height, Function0 onClickItem, String notAvailableNoticeText) {
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(onClickItem, "onClickItem");
            Intrinsics.checkNotNullParameter(notAvailableNoticeText, "notAvailableNoticeText");
            return new NotAvailableCard(id, imageUrl, name, height, onClickItem, notAvailableNoticeText);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof NotAvailableCard)) {
                return false;
            }
            NotAvailableCard notAvailableCard = (NotAvailableCard) other;
            return Intrinsics.areEqual(this.id, notAvailableCard.id) && Intrinsics.areEqual(this.imageUrl, notAvailableCard.imageUrl) && Intrinsics.areEqual(this.name, notAvailableCard.name) && Intrinsics.areEqual(this.height, notAvailableCard.height) && Intrinsics.areEqual(this.onClickItem, notAvailableCard.onClickItem) && Intrinsics.areEqual(this.notAvailableNoticeText, notAvailableCard.notAvailableNoticeText);
        }

        public final String getHeight() {
            return this.height;
        }

        @Override // com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.model.SHDRChooseAnExperienceItem
        public String getId() {
            return this.id;
        }

        public final String getImageUrl() {
            return this.imageUrl;
        }

        public final String getName() {
            return this.name;
        }

        public final String getNotAvailableNoticeText() {
            return this.notAvailableNoticeText;
        }

        public final Function0 getOnClickItem() {
            return this.onClickItem;
        }

        public int hashCode() {
            int iHashCode = this.id.hashCode() * 31;
            String str = this.imageUrl;
            int iHashCode2 = (((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.name.hashCode()) * 31;
            String str2 = this.height;
            return ((((iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31) + this.onClickItem.hashCode()) * 31) + this.notAvailableNoticeText.hashCode();
        }

        public String toString() {
            return "NotAvailableCard(id=" + this.id + ", imageUrl=" + this.imageUrl + ", name=" + this.name + ", height=" + this.height + ", onClickItem=" + this.onClickItem + ", notAvailableNoticeText=" + this.notAvailableNoticeText + ")";
        }
    }

    private SHDRChooseAnExperienceItem(String str) {
        this.id = str;
    }

    public /* synthetic */ SHDRChooseAnExperienceItem(String str, DefaultConstructorMarker defaultConstructorMarker) {
        this(str);
    }

    public String getId() {
        return this.id;
    }
}
