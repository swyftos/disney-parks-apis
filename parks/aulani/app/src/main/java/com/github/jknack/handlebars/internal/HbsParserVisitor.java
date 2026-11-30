package com.github.jknack.handlebars.internal;

import org.antlr.v4.runtime.tree.ParseTreeVisitor;

/* JADX INFO: loaded from: aulani-dex\classes5.dex */
public interface HbsParserVisitor<T> extends ParseTreeVisitor<T> {
    T visitAmpvar(HbsParser.AmpvarContext ampvarContext);

    T visitBlock(HbsParser.BlockContext blockContext);

    T visitBody(HbsParser.BodyContext bodyContext);

    T visitBoolHash(HbsParser.BoolHashContext boolHashContext);

    T visitBoolParam(HbsParser.BoolParamContext boolParamContext);

    T visitCharHash(HbsParser.CharHashContext charHashContext);

    T visitCharParam(HbsParser.CharParamContext charParamContext);

    T visitComment(HbsParser.CommentContext commentContext);

    T visitDelimiters(HbsParser.DelimitersContext delimitersContext);

    T visitElseBlock(HbsParser.ElseBlockContext elseBlockContext);

    T visitEscape(HbsParser.EscapeContext escapeContext);

    T visitHash(HbsParser.HashContext hashContext);

    T visitIntHash(HbsParser.IntHashContext intHashContext);

    T visitIntParam(HbsParser.IntParamContext intParamContext);

    T visitNewline(HbsParser.NewlineContext newlineContext);

    T visitPartial(HbsParser.PartialContext partialContext);

    T visitRefHash(HbsParser.RefHashContext refHashContext);

    T visitRefPram(HbsParser.RefPramContext refPramContext);

    T visitSexpr(HbsParser.SexprContext sexprContext);

    T visitSpaces(HbsParser.SpacesContext spacesContext);

    T visitStatement(HbsParser.StatementContext statementContext);

    T visitStringHash(HbsParser.StringHashContext stringHashContext);

    T visitStringParam(HbsParser.StringParamContext stringParamContext);

    T visitSubexpression(HbsParser.SubexpressionContext subexpressionContext);

    T visitTemplate(HbsParser.TemplateContext templateContext);

    T visitText(HbsParser.TextContext textContext);

    T visitTvar(HbsParser.TvarContext tvarContext);

    T visitUnless(HbsParser.UnlessContext unlessContext);

    T visitVar(HbsParser.VarContext varContext);
}
