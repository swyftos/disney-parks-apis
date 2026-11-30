package com.disney.wdpro.ma.support.couchbase;

import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes16.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001:\u0001\u0004J\b\u0010\u0002\u001a\u00020\u0003H&¨\u0006\u0005À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/ma/support/couchbase/MagicAccessDocumentValidation;", "", "isValid", "Lcom/disney/wdpro/ma/support/couchbase/MagicAccessDocumentValidation$ValidationResult;", "ValidationResult", "ma-couchbase_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface MagicAccessDocumentValidation {

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\u0006\u0007B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003J\u0011\u0010\u0004\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0000H\u0086\u0002\u0082\u0001\u0002\b\t¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/ma/support/couchbase/MagicAccessDocumentValidation$ValidationResult;", "", "<init>", "()V", "plus", "otherValidation", "Successful", "Failed", "Lcom/disney/wdpro/ma/support/couchbase/MagicAccessDocumentValidation$ValidationResult$Failed;", "Lcom/disney/wdpro/ma/support/couchbase/MagicAccessDocumentValidation$ValidationResult$Successful;", "ma-couchbase_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static abstract class ValidationResult {

        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006B\u0011\b\u0016\u0012\u0006\u0010\u0007\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\bR\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/ma/support/couchbase/MagicAccessDocumentValidation$ValidationResult$Failed;", "Lcom/disney/wdpro/ma/support/couchbase/MagicAccessDocumentValidation$ValidationResult;", "missingFields", "", "", "<init>", "(Ljava/util/List;)V", "missingField", "(Ljava/lang/String;)V", "getMissingFields", "()Ljava/util/List;", "ma-couchbase_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class Failed extends ValidationResult {

            @NotNull
            private final List<String> missingFields;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Failed(@NotNull List<String> list) {
                super(null);
                Intrinsics.checkNotNullParameter(list, "missingFields");
                this.missingFields = list;
            }

            @NotNull
            public final List<String> getMissingFields() {
                return this.missingFields;
            }

            /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
            public Failed(@NotNull String str) {
                this((List<String>) CollectionsKt.listOf(str));
                Intrinsics.checkNotNullParameter(str, "missingField");
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/ma/support/couchbase/MagicAccessDocumentValidation$ValidationResult$Successful;", "Lcom/disney/wdpro/ma/support/couchbase/MagicAccessDocumentValidation$ValidationResult;", "<init>", "()V", "ma-couchbase_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class Successful extends ValidationResult {

            @NotNull
            public static final Successful INSTANCE = new Successful();

            private Successful() {
                super(null);
            }
        }

        public /* synthetic */ ValidationResult(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final ValidationResult plus(@NotNull ValidationResult otherValidation) {
            Intrinsics.checkNotNullParameter(otherValidation, "otherValidation");
            if ((this instanceof Successful) && (otherValidation instanceof Failed)) {
                return otherValidation;
            }
            boolean z = this instanceof Failed;
            if (z && (otherValidation instanceof Failed)) {
                return new Failed((List<String>) CollectionsKt.plus(((Failed) this).getMissingFields(), ((Failed) otherValidation).getMissingFields()));
            }
            return (z && (otherValidation instanceof Successful)) ? this : Successful.INSTANCE;
        }

        private ValidationResult() {
        }
    }

    @NotNull
    ValidationResult isValid();
}
