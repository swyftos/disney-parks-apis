package com.disney.wdpro.eservices_ui.resort.self_encode.data.remote.models;

import com.disney.wdpro.eservices_ui.resort.self_encode.domain.entities.PhoneNumber;
import com.disney.wdpro.eservices_ui.resort.self_encode.domain.entities.SelfEncodeStrings;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0097\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J#\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/eservices_ui/resort/self_encode/data/remote/models/SelfEncodeConfigurationModel;", "", "strings", "Lcom/disney/wdpro/eservices_ui/resort/self_encode/domain/entities/SelfEncodeStrings;", "phoneNumbers", "", "Lcom/disney/wdpro/eservices_ui/resort/self_encode/domain/entities/PhoneNumber;", "<init>", "(Lcom/disney/wdpro/eservices_ui/resort/self_encode/domain/entities/SelfEncodeStrings;Ljava/util/List;)V", "getStrings", "()Lcom/disney/wdpro/eservices_ui/resort/self_encode/domain/entities/SelfEncodeStrings;", "getPhoneNumbers", "()Ljava/util/List;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "resort-ui_keyRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public /* data */ class SelfEncodeConfigurationModel {

    @NotNull
    private final List<PhoneNumber> phoneNumbers;

    @NotNull
    private final SelfEncodeStrings strings;

    /* JADX WARN: Multi-variable type inference failed */
    public SelfEncodeConfigurationModel(@NotNull SelfEncodeStrings selfEncodeStrings, @NotNull List<? extends PhoneNumber> list) {
        Intrinsics.checkNotNullParameter(selfEncodeStrings, "strings");
        Intrinsics.checkNotNullParameter(list, "phoneNumbers");
        this.strings = selfEncodeStrings;
        this.phoneNumbers = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ SelfEncodeConfigurationModel copy$default(SelfEncodeConfigurationModel selfEncodeConfigurationModel, SelfEncodeStrings selfEncodeStrings, List list, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: copy");
        }
        if ((i & 1) != 0) {
            selfEncodeStrings = selfEncodeConfigurationModel.getStrings();
        }
        if ((i & 2) != 0) {
            list = selfEncodeConfigurationModel.getPhoneNumbers();
        }
        return selfEncodeConfigurationModel.copy(selfEncodeStrings, list);
    }

    @NotNull
    public final SelfEncodeStrings component1() {
        return getStrings();
    }

    @NotNull
    public final List<PhoneNumber> component2() {
        return getPhoneNumbers();
    }

    @NotNull
    public final SelfEncodeConfigurationModel copy(@NotNull SelfEncodeStrings strings, @NotNull List<? extends PhoneNumber> phoneNumbers) {
        Intrinsics.checkNotNullParameter(strings, "strings");
        Intrinsics.checkNotNullParameter(phoneNumbers, "phoneNumbers");
        return new SelfEncodeConfigurationModel(strings, phoneNumbers);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SelfEncodeConfigurationModel)) {
            return false;
        }
        SelfEncodeConfigurationModel selfEncodeConfigurationModel = (SelfEncodeConfigurationModel) other;
        return Intrinsics.areEqual(getStrings(), selfEncodeConfigurationModel.getStrings()) && Intrinsics.areEqual(getPhoneNumbers(), selfEncodeConfigurationModel.getPhoneNumbers());
    }

    @NotNull
    public List<PhoneNumber> getPhoneNumbers() {
        return this.phoneNumbers;
    }

    @NotNull
    public SelfEncodeStrings getStrings() {
        return this.strings;
    }

    public int hashCode() {
        return (getStrings().hashCode() * 31) + getPhoneNumbers().hashCode();
    }

    @NotNull
    public String toString() {
        return "SelfEncodeConfigurationModel(strings=" + getStrings() + ", phoneNumbers=" + getPhoneNumbers() + ")";
    }
}
