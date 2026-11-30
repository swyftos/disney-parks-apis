package com.disney.wdpro.eservices_ui.resort.self_encode.data.remote.models;

import com.disney.wdpro.eservices_ui.resort.self_encode.domain.entities.PhoneNumber;
import com.disney.wdpro.eservices_ui.resort.self_encode.domain.entities.SelfEncode;
import com.disney.wdpro.eservices_ui.resort.self_encode.domain.entities.SelfEncodeStrings;
import com.disney.wdpro.eservices_ui.resort.self_encode.domain.interfaces.Mappable;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0097\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\b\u0010\tJ\b\u0010\n\u001a\u00020\u0002H\u0016J\t\u0010\u000b\u001a\u00020\u0004HÂ\u0003J\u000f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006HÂ\u0003J#\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00042\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u000e\u0010\u0003\u001a\u00020\u0004X\u0092\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0092\u000e¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/eservices_ui/resort/self_encode/data/remote/models/SelfEncodeModel;", "Lcom/disney/wdpro/eservices_ui/resort/self_encode/domain/interfaces/Mappable;", "Lcom/disney/wdpro/eservices_ui/resort/self_encode/domain/entities/SelfEncode;", "strings", "Lcom/disney/wdpro/eservices_ui/resort/self_encode/domain/entities/SelfEncodeStrings;", "phoneNumbers", "", "Lcom/disney/wdpro/eservices_ui/resort/self_encode/domain/entities/PhoneNumber;", "<init>", "(Lcom/disney/wdpro/eservices_ui/resort/self_encode/domain/entities/SelfEncodeStrings;Ljava/util/List;)V", "toModel", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "resort-ui_keyRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public /* data */ class SelfEncodeModel implements Mappable<SelfEncode> {

    @NotNull
    private List<? extends PhoneNumber> phoneNumbers;

    @NotNull
    private SelfEncodeStrings strings;

    public SelfEncodeModel(@NotNull SelfEncodeStrings selfEncodeStrings, @NotNull List<? extends PhoneNumber> list) {
        Intrinsics.checkNotNullParameter(selfEncodeStrings, "strings");
        Intrinsics.checkNotNullParameter(list, "phoneNumbers");
        this.strings = selfEncodeStrings;
        this.phoneNumbers = list;
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    private final SelfEncodeStrings getStrings() {
        return this.strings;
    }

    private final List<PhoneNumber> component2() {
        return this.phoneNumbers;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ SelfEncodeModel copy$default(SelfEncodeModel selfEncodeModel, SelfEncodeStrings selfEncodeStrings, List list, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: copy");
        }
        if ((i & 1) != 0) {
            selfEncodeStrings = selfEncodeModel.strings;
        }
        if ((i & 2) != 0) {
            list = selfEncodeModel.phoneNumbers;
        }
        return selfEncodeModel.copy(selfEncodeStrings, list);
    }

    @NotNull
    public final SelfEncodeModel copy(@NotNull SelfEncodeStrings strings, @NotNull List<? extends PhoneNumber> phoneNumbers) {
        Intrinsics.checkNotNullParameter(strings, "strings");
        Intrinsics.checkNotNullParameter(phoneNumbers, "phoneNumbers");
        return new SelfEncodeModel(strings, phoneNumbers);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SelfEncodeModel)) {
            return false;
        }
        SelfEncodeModel selfEncodeModel = (SelfEncodeModel) other;
        return Intrinsics.areEqual(this.strings, selfEncodeModel.strings) && Intrinsics.areEqual(this.phoneNumbers, selfEncodeModel.phoneNumbers);
    }

    public int hashCode() {
        return (this.strings.hashCode() * 31) + this.phoneNumbers.hashCode();
    }

    @NotNull
    public String toString() {
        return "SelfEncodeModel(strings=" + this.strings + ", phoneNumbers=" + this.phoneNumbers + ")";
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.disney.wdpro.eservices_ui.resort.self_encode.domain.interfaces.Mappable
    @NotNull
    public SelfEncode toModel() {
        return new SelfEncode(this.strings.getTitle(), this.strings.getLoaderTitle(), this.strings.getReadyToEncode(), this.strings.getSuccessEncode(), this.strings.getErrorEncode(), this.phoneNumbers, this.strings.getInterstitial());
    }
}
