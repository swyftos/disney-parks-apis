package hp;

import com.couchbase.lite.Collection;
import com.couchbase.lite.DataSource;
import com.couchbase.lite.Database;
import com.couchbase.lite.Expression;
import com.couchbase.lite.Meta;
import com.couchbase.lite.QueryBuilder;
import com.couchbase.lite.SelectResult;
import com.couchbase.lite.Where;
import com.disney.wdpro.facility.dto.CategoriesResponseDTO;
import com.disney.wdpro.facility.model.Category;
import com.disney.wdpro.facility.model.CategoryListItem;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \u00172\u00020\u0001:\u0001\u0013B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\tH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u001d\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00122\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0015R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0016R\u0014\u0010\u0006\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0016¨\u0006\u0018"}, d2 = {"Lhp/w;", "Ljs/l;", "Lep/w;", "database", "Lep/i;", "categoryChannel", "categoryListChannel", "<init>", "(Lep/w;Lep/i;Lep/i;)V", "", "Lcom/disney/wdpro/facility/model/CategoryListItem;", "c", "()Ljava/util/List;", "", "categoryId", "Lcom/disney/wdpro/facility/model/Category;", "b", "(Ljava/lang/String;)Lcom/disney/wdpro/facility/model/Category;", "Ldp/g;", "a", "(Ljava/lang/String;)Ldp/g;", "Lep/w;", "Lep/i;", "Companion", "dash-android_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCBFacilityCategoryDAO.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CBFacilityCategoryDAO.kt\ncom/disney/wdpro/dash/dao/CBFacilityCategoryDAO\n+ 2 SelectAllDeserializer.kt\ncom/disney/wdpro/dash/util/SelectAllDeserializer$Companion\n*L\n1#1,64:1\n23#2:65\n*S KotlinDebug\n*F\n+ 1 CBFacilityCategoryDAO.kt\ncom/disney/wdpro/dash/dao/CBFacilityCategoryDAO\n*L\n57#1:65\n*E\n"})
public final class w implements js.l {
    private final ln0.i categoryChannel;
    private final ln0.i categoryListChannel;
    private final ln0.w database;

    public w(ln0.w wVar, ln0.i iVar, ln0.i iVar2) {
        Intrinsics.checkNotNullParameter(wVar, "database");
        Intrinsics.checkNotNullParameter(iVar, "categoryChannel");
        Intrinsics.checkNotNullParameter(iVar2, "categoryListChannel");
        this.database = wVar;
        this.categoryChannel = iVar;
        this.categoryListChannel = iVar2;
    }

    @Override // js.l
    public dp.g<Category> a(String categoryId) {
        Intrinsics.checkNotNullParameter(categoryId, "categoryId");
        ln0.w wVar = this.database;
        dp.g<Category> document = wVar.getDocument(wVar.getDocumentMetaId(categoryId, this.categoryChannel), Category.class, null);
        Intrinsics.checkNotNullExpressionValue(document, "getDocument(...)");
        return document;
    }

    @Override // js.l
    public Category b(String categoryId) {
        Intrinsics.checkNotNullParameter(categoryId, "categoryId");
        Database databaseH = this.database.H();
        Intrinsics.checkNotNullExpressionValue(databaseH, "getDatabase(...)");
        Collection collectionA = kp.g.a(databaseH);
        if (collectionA == null) {
            return null;
        }
        Where where = QueryBuilder.select(new SelectResult[]{SelectResult.all()}).from(DataSource.collection(collectionA)).where(Meta.id.equalTo(Expression.string(this.database.getDocumentMetaId(categoryId, this.categoryChannel))));
        Intrinsics.checkNotNullExpressionValue(where, "where(...)");
        return (Category) CollectionsKt.firstOrNull(new ln0.c(where, null, new kp.j(Category.class), null, 10, null));
    }

    @Override // js.l
    public List<CategoryListItem> c() {
        List<CategoryListItem> categories;
        Database databaseH = this.database.H();
        Intrinsics.checkNotNullExpressionValue(databaseH, "getDatabase(...)");
        Collection collectionA = kp.g.a(databaseH);
        if (collectionA == null) {
            return CollectionsKt.emptyList();
        }
        Where where = QueryBuilder.select(new SelectResult[]{SelectResult.property("categories")}).from(DataSource.collection(collectionA)).where(Meta.id.equalTo(Expression.string(this.database.getDocumentMetaId("category-list", this.categoryListChannel))));
        Intrinsics.checkNotNullExpressionValue(where, "where(...)");
        CategoriesResponseDTO categoriesResponseDTO = (CategoriesResponseDTO) CollectionsKt.firstOrNull(new ln0.c(where, CategoriesResponseDTO.class, null, null, 12, null));
        return (categoriesResponseDTO == null || (categories = categoriesResponseDTO.getCategories()) == null) ? CollectionsKt.emptyList() : categories;
    }
}
