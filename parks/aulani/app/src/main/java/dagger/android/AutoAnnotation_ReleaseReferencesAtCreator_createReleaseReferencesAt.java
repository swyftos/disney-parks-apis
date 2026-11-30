package dagger.android;

/* JADX INFO: loaded from: aulani-dex\classes5.dex */
final class AutoAnnotation_ReleaseReferencesAtCreator_createReleaseReferencesAt implements ReleaseReferencesAt {
    private final int value;

    AutoAnnotation_ReleaseReferencesAtCreator_createReleaseReferencesAt(int value) {
        this.value = value;
    }

    @Override // java.lang.annotation.Annotation
    public Class<? extends ReleaseReferencesAt> annotationType() {
        return ReleaseReferencesAt.class;
    }

    @Override // dagger.android.ReleaseReferencesAt
    public int value() {
        return this.value;
    }

    @Override // java.lang.annotation.Annotation
    public String toString() {
        StringBuilder sb = new StringBuilder("@dagger.android.ReleaseReferencesAt(");
        sb.append(this.value);
        return sb.append(')').toString();
    }

    @Override // java.lang.annotation.Annotation
    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        return (o instanceof ReleaseReferencesAt) && this.value == ((ReleaseReferencesAt) o).value();
    }

    @Override // java.lang.annotation.Annotation
    public int hashCode() {
        return this.value ^ 1335633679;
    }
}
