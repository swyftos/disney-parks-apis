package com.disney.wdpro.eservices_ui.olci.detail;

import androidx.lifecycle.m0;
import androidx.lifecycle.r0;
import com.disney.wdpro.commons.monitor.v;
import com.disney.wdpro.eservices_ui.olci.base.OlciViewModelBase;
import com.disney.wdpro.eservices_ui.olci.data.dto.checkin.PetInfo;
import com.disney.wdpro.eservices_ui.olci.data.dto.content.PetPolicySection;
import com.looksery.sdk.listener.AnalyticsListener;
import java.time.Instant;
import java.time.format.DateTimeFormatter;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\b\u0017\u0018\u00002\u00020\u0001:\u0002'(B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000f\u0010\rJ#\u0010\u0014\u001a\u00020\u000b2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0016¢\u0006\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\u00168\u0012X\u0092\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u001a\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001a8\u0012X\u0092\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0018\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0012@\u0012X\u0092\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\u001eR\u0016\u0010\u001f\u001a\u00020\u00068\u0012@\u0012X\u0092\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u001a\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00170!8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\"\u0010#R\u001a\u0010&\u001a\b\u0012\u0004\u0012\u00020\u001b0!8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b%\u0010#¨\u0006)"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/detail/PetPolicyViewModel;", "Lcom/disney/wdpro/eservices_ui/olci/base/OlciViewModelBase;", "Lcom/disney/wdpro/commons/monitor/v;", "reachabilityMonitor", "<init>", "(Lcom/disney/wdpro/commons/monitor/v;)V", "", AnalyticsListener.ANALYTICS_COUNT_KEY, "", "setPetsCounter", "(I)Z", "", "onContinue", "()V", "onCancel", "onLearnMore", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/PetPolicySection;", "petPolicySection", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/checkin/PetInfo;", "petInfo", "loadData", "(Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/PetPolicySection;Lcom/disney/wdpro/eservices_ui/olci/data/dto/checkin/PetInfo;)V", "Landroidx/lifecycle/r0;", "Lcom/disney/wdpro/eservices_ui/olci/detail/PetPolicyViewModel$State;", "petPolicyStatesMutableLiveData", "Landroidx/lifecycle/r0;", "Lcom/disney/wdpro/commons/livedata/b;", "Lcom/disney/wdpro/eservices_ui/olci/detail/PetPolicyViewModel$Event;", "petPolicyEventsMutableLiveData", "Lcom/disney/wdpro/commons/livedata/b;", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/PetPolicySection;", "petsCount", "I", "Landroidx/lifecycle/m0;", "getPetPolicyStatesLiveData", "()Landroidx/lifecycle/m0;", "petPolicyStatesLiveData", "getPetPolicyEventsLiveData", "petPolicyEventsLiveData", "State", "Event", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public class PetPolicyViewModel extends OlciViewModelBase {
    public static final int $stable = 8;

    @NotNull
    private final com.disney.wdpro.commons.livedata.b<Event> petPolicyEventsMutableLiveData;

    @Nullable
    private PetPolicySection petPolicySection;

    @NotNull
    private final r0<State> petPolicyStatesMutableLiveData;
    private int petsCount;

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/detail/PetPolicyViewModel$Event;", "", "<init>", "()V", "SaveData", "ShowTermsAndConditions", "Cancel", "Lcom/disney/wdpro/eservices_ui/olci/detail/PetPolicyViewModel$Event$Cancel;", "Lcom/disney/wdpro/eservices_ui/olci/detail/PetPolicyViewModel$Event$SaveData;", "Lcom/disney/wdpro/eservices_ui/olci/detail/PetPolicyViewModel$Event$ShowTermsAndConditions;", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static abstract class Event {
        public static final int $stable = 0;

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/detail/PetPolicyViewModel$Event$Cancel;", "Lcom/disney/wdpro/eservices_ui/olci/detail/PetPolicyViewModel$Event;", "<init>", "()V", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class Cancel extends Event {
            public static final int $stable = 0;

            @NotNull
            public static final Cancel INSTANCE = new Cancel();

            private Cancel() {
                super(null);
            }
        }

        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/detail/PetPolicyViewModel$Event$SaveData;", "Lcom/disney/wdpro/eservices_ui/olci/detail/PetPolicyViewModel$Event;", "info", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/checkin/PetInfo;", "<init>", "(Lcom/disney/wdpro/eservices_ui/olci/data/dto/checkin/PetInfo;)V", "getInfo", "()Lcom/disney/wdpro/eservices_ui/olci/data/dto/checkin/PetInfo;", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class SaveData extends Event {
            public static final int $stable = 0;

            @NotNull
            private final PetInfo info;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public SaveData(@NotNull PetInfo petInfo) {
                super(null);
                Intrinsics.checkNotNullParameter(petInfo, "info");
                this.info = petInfo;
            }

            @NotNull
            public final PetInfo getInfo() {
                return this.info;
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/detail/PetPolicyViewModel$Event$ShowTermsAndConditions;", "Lcom/disney/wdpro/eservices_ui/olci/detail/PetPolicyViewModel$Event;", "<init>", "()V", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class ShowTermsAndConditions extends Event {
            public static final int $stable = 0;

            @NotNull
            public static final ShowTermsAndConditions INSTANCE = new ShowTermsAndConditions();

            private ShowTermsAndConditions() {
                super(null);
            }
        }

        public /* synthetic */ Event(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Event() {
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0001\u0004B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0001\u0005¨\u0006\u0006"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/detail/PetPolicyViewModel$State;", "", "<init>", "()V", "Loaded", "Lcom/disney/wdpro/eservices_ui/olci/detail/PetPolicyViewModel$State$Loaded;", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static abstract class State {
        public static final int $stable = 0;

        public /* synthetic */ State(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private State() {
        }

        @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B%\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/detail/PetPolicyViewModel$State$Loaded;", "Lcom/disney/wdpro/eservices_ui/olci/detail/PetPolicyViewModel$State;", "petPolicySection", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/PetPolicySection;", "petCount", "", "firstTime", "", "<init>", "(Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/PetPolicySection;IZ)V", "getPetPolicySection", "()Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/PetPolicySection;", "getPetCount", "()I", "getFirstTime", "()Z", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class Loaded extends State {
            public static final int $stable = 8;
            private final boolean firstTime;
            private final int petCount;

            @Nullable
            private final PetPolicySection petPolicySection;

            public Loaded(@Nullable PetPolicySection petPolicySection, int i, boolean z) {
                super(null);
                this.petPolicySection = petPolicySection;
                this.petCount = i;
                this.firstTime = z;
            }

            public final boolean getFirstTime() {
                return this.firstTime;
            }

            public final int getPetCount() {
                return this.petCount;
            }

            @Nullable
            public final PetPolicySection getPetPolicySection() {
                return this.petPolicySection;
            }

            public /* synthetic */ Loaded(PetPolicySection petPolicySection, int i, boolean z, int i2, DefaultConstructorMarker defaultConstructorMarker) {
                this(petPolicySection, (i2 & 2) != 0 ? 0 : i, (i2 & 4) != 0 ? true : z);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @Inject
    public PetPolicyViewModel(@NotNull v vVar) {
        super(vVar);
        Intrinsics.checkNotNullParameter(vVar, "reachabilityMonitor");
        this.petPolicyStatesMutableLiveData = new r0<>();
        this.petPolicyEventsMutableLiveData = new com.disney.wdpro.commons.livedata.b<>();
    }

    @NotNull
    public m0<Event> getPetPolicyEventsLiveData() {
        return this.petPolicyEventsMutableLiveData;
    }

    @NotNull
    public m0<State> getPetPolicyStatesLiveData() {
        return this.petPolicyStatesMutableLiveData;
    }

    public void loadData(@Nullable PetPolicySection petPolicySection, @Nullable PetInfo petInfo) {
        r0<State> r0Var = this.petPolicyStatesMutableLiveData;
        if (!Intrinsics.areEqual(this.petPolicyEventsMutableLiveData.getValue(), Event.ShowTermsAndConditions.INSTANCE)) {
            this.petsCount = petInfo != null ? petInfo.getPetCount() : 0;
        }
        r0Var.setValue(new State.Loaded(petPolicySection, this.petsCount, petInfo == null || petInfo.getPetCount() == 0));
        this.petPolicySection = petPolicySection;
    }

    public void onCancel() {
        this.petPolicyEventsMutableLiveData.setValue(Event.Cancel.INSTANCE);
    }

    public void onContinue() {
        com.disney.wdpro.commons.livedata.b<Event> bVar = this.petPolicyEventsMutableLiveData;
        int i = this.petsCount;
        bVar.setValue(new Event.SaveData(new PetInfo(i, null, i > 0 ? DateTimeFormatter.ISO_INSTANT.format(Instant.now()) : null, 2, null)));
    }

    public void onLearnMore() {
        this.petPolicyEventsMutableLiveData.setValue(Event.ShowTermsAndConditions.INSTANCE);
    }

    public boolean setPetsCounter(int count) {
        boolean z = this.petsCount != count;
        this.petsCount = count;
        return z;
    }
}
