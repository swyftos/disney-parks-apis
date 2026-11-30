package com.github.jknack.handlebars.internal;

import org.antlr.v4.runtime.tree.AbstractParseTreeVisitor;

/* JADX INFO: loaded from: aulani-dex\classes5.dex */
public class HbsParserBaseVisitor<T> extends AbstractParseTreeVisitor<T> implements HbsParserVisitor<T> {
    @Override // com.github.jknack.handlebars.internal.HbsParserVisitor
    public T visitBody(HbsParser.BodyContext bodyContext) {
        return (T) visitChildren(bodyContext);
    }

    @Override // com.github.jknack.handlebars.internal.HbsParserVisitor
    public T visitBoolHash(HbsParser.BoolHashContext boolHashContext) {
        return (T) visitChildren(boolHashContext);
    }

    public T visitVar(HbsParser.VarContext varContext) {
        return (T) visitChildren(varContext);
    }

    @Override // com.github.jknack.handlebars.internal.HbsParserVisitor
    public T visitCharHash(HbsParser.CharHashContext charHashContext) {
        return (T) visitChildren(charHashContext);
    }

    @Override // com.github.jknack.handlebars.internal.HbsParserVisitor
    public T visitElseBlock(HbsParser.ElseBlockContext elseBlockContext) {
        return (T) visitChildren(elseBlockContext);
    }

    @Override // com.github.jknack.handlebars.internal.HbsParserVisitor
    public T visitSexpr(HbsParser.SexprContext sexprContext) {
        return (T) visitChildren(sexprContext);
    }

    public T visitBlock(HbsParser.BlockContext blockContext) {
        return (T) visitChildren(blockContext);
    }

    @Override // com.github.jknack.handlebars.internal.HbsParserVisitor
    public T visitEscape(HbsParser.EscapeContext escapeContext) {
        return (T) visitChildren(escapeContext);
    }

    public T visitTvar(HbsParser.TvarContext tvarContext) {
        return (T) visitChildren(tvarContext);
    }

    public T visitUnless(HbsParser.UnlessContext unlessContext) {
        return (T) visitChildren(unlessContext);
    }

    @Override // com.github.jknack.handlebars.internal.HbsParserVisitor
    public T visitSubexpression(HbsParser.SubexpressionContext subexpressionContext) {
        return (T) visitChildren(subexpressionContext);
    }

    @Override // com.github.jknack.handlebars.internal.HbsParserVisitor
    public T visitTemplate(HbsParser.TemplateContext templateContext) {
        return (T) visitChildren(templateContext);
    }

    @Override // com.github.jknack.handlebars.internal.HbsParserVisitor
    public T visitSpaces(HbsParser.SpacesContext spacesContext) {
        return (T) visitChildren(spacesContext);
    }

    @Override // com.github.jknack.handlebars.internal.HbsParserVisitor
    public T visitText(HbsParser.TextContext textContext) {
        return (T) visitChildren(textContext);
    }

    public T visitAmpvar(HbsParser.AmpvarContext ampvarContext) {
        return (T) visitChildren(ampvarContext);
    }

    @Override // com.github.jknack.handlebars.internal.HbsParserVisitor
    public T visitBoolParam(HbsParser.BoolParamContext boolParamContext) {
        return (T) visitChildren(boolParamContext);
    }

    public T visitDelimiters(HbsParser.DelimitersContext delimitersContext) {
        return (T) visitChildren(delimitersContext);
    }

    @Override // com.github.jknack.handlebars.internal.HbsParserVisitor
    public T visitHash(HbsParser.HashContext hashContext) {
        return (T) visitChildren(hashContext);
    }

    @Override // com.github.jknack.handlebars.internal.HbsParserVisitor
    public T visitRefHash(HbsParser.RefHashContext refHashContext) {
        return (T) visitChildren(refHashContext);
    }

    @Override // com.github.jknack.handlebars.internal.HbsParserVisitor
    public T visitStringHash(HbsParser.StringHashContext stringHashContext) {
        return (T) visitChildren(stringHashContext);
    }

    public T visitPartial(HbsParser.PartialContext partialContext) {
        return (T) visitChildren(partialContext);
    }

    @Override // com.github.jknack.handlebars.internal.HbsParserVisitor
    public T visitCharParam(HbsParser.CharParamContext charParamContext) {
        return (T) visitChildren(charParamContext);
    }

    @Override // com.github.jknack.handlebars.internal.HbsParserVisitor
    public T visitStatement(HbsParser.StatementContext statementContext) {
        return (T) visitChildren(statementContext);
    }

    @Override // com.github.jknack.handlebars.internal.HbsParserVisitor
    public T visitIntHash(HbsParser.IntHashContext intHashContext) {
        return (T) visitChildren(intHashContext);
    }

    @Override // com.github.jknack.handlebars.internal.HbsParserVisitor
    public T visitNewline(HbsParser.NewlineContext newlineContext) {
        return (T) visitChildren(newlineContext);
    }

    @Override // com.github.jknack.handlebars.internal.HbsParserVisitor
    public T visitRefPram(HbsParser.RefPramContext refPramContext) {
        return (T) visitChildren(refPramContext);
    }

    @Override // com.github.jknack.handlebars.internal.HbsParserVisitor
    public T visitIntParam(HbsParser.IntParamContext intParamContext) {
        return (T) visitChildren(intParamContext);
    }

    @Override // com.github.jknack.handlebars.internal.HbsParserVisitor
    public T visitStringParam(HbsParser.StringParamContext stringParamContext) {
        return (T) visitChildren(stringParamContext);
    }

    public T visitComment(HbsParser.CommentContext commentContext) {
        return (T) visitChildren(commentContext);
    }
}
