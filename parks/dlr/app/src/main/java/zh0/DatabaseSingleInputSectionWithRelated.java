package zh0;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: zh0.k, reason: from toString */
/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0080\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\u0018R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001b\u0010\u001d\u001a\u0004\b\u0019\u0010\u001eR\u001c\u0010\t\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b\u001f\u0010!¨\u0006\""}, d2 = {"Lzh0/k;", "", "Lzh0/i;", "base", "Lzh0/d$b$a;", "selectInput", "Lzh0/d$a;", "datePickerInput", "Lzh0/d$c;", "textInput", "<init>", "(Lzh0/i;Lzh0/d$b$a;Lzh0/d$a;Lzh0/d$c;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Lzh0/i;", "()Lzh0/i;", "b", "Lzh0/d$b$a;", "c", "()Lzh0/d$b$a;", "Lzh0/d$a;", "()Lzh0/d$a;", "d", "Lzh0/d$c;", "()Lzh0/d$c;", "database_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class DatabaseSingleInputSectionWithRelated {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    private final i base;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    @Nullable
    private final d.DatabaseSelectInput.DatabaseSelectInputWithRelated selectInput;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    @Nullable
    private final d.a datePickerInput;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    @Nullable
    private final d.c textInput;

    public DatabaseSingleInputSectionWithRelated(@NotNull i iVar, @Nullable d.DatabaseSelectInput.DatabaseSelectInputWithRelated databaseSelectInputWithRelated, @Nullable d.a aVar, @Nullable d.c cVar) {
        Intrinsics.checkNotNullParameter(iVar, "base");
        this.base = iVar;
        this.selectInput = databaseSelectInputWithRelated;
        this.datePickerInput = aVar;
        this.textInput = cVar;
    }

    @NotNull
    /* JADX INFO: renamed from: a, reason: from getter */
    public final i getBase() {
        return this.base;
    }

    @Nullable
    /* JADX INFO: renamed from: b, reason: from getter */
    public final d.a getDatePickerInput() {
        return this.datePickerInput;
    }

    @Nullable
    /* JADX INFO: renamed from: c, reason: from getter */
    public final d.DatabaseSelectInput.DatabaseSelectInputWithRelated getSelectInput() {
        return this.selectInput;
    }

    @Nullable
    /* JADX INFO: renamed from: d, reason: from getter */
    public final d.c getTextInput() {
        return this.textInput;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DatabaseSingleInputSectionWithRelated)) {
            return false;
        }
        DatabaseSingleInputSectionWithRelated databaseSingleInputSectionWithRelated = (DatabaseSingleInputSectionWithRelated) other;
        return Intrinsics.areEqual(this.base, databaseSingleInputSectionWithRelated.base) && Intrinsics.areEqual(this.selectInput, databaseSingleInputSectionWithRelated.selectInput) && Intrinsics.areEqual(this.datePickerInput, databaseSingleInputSectionWithRelated.datePickerInput) && Intrinsics.areEqual(this.textInput, databaseSingleInputSectionWithRelated.textInput);
    }

    public int hashCode() {
        int iHashCode = this.base.hashCode() * 31;
        d.DatabaseSelectInput.DatabaseSelectInputWithRelated databaseSelectInputWithRelated = this.selectInput;
        int iHashCode2 = (iHashCode + (databaseSelectInputWithRelated == null ? 0 : databaseSelectInputWithRelated.hashCode())) * 31;
        d.a aVar = this.datePickerInput;
        int iHashCode3 = (iHashCode2 + (aVar == null ? 0 : aVar.hashCode())) * 31;
        d.c cVar = this.textInput;
        return iHashCode3 + (cVar != null ? cVar.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "DatabaseSingleInputSectionWithRelated(base=" + this.base + ", selectInput=" + this.selectInput + ", datePickerInput=" + this.datePickerInput + ", textInput=" + this.textInput + ")";
    }
}
