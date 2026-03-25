INSERT INTO servicos (nome, descricao, preco_unitario, custo_unitario, categoria)
SELECT 'Plano Starter (ate 3 usuarios)',
       'Acesso a plataforma ESG GreenTrack para ate 3 usuarios com relatorios basicos',
       590.00, 150.00, 'ASSINATURA'
WHERE NOT EXISTS (SELECT 1 FROM servicos WHERE nome = 'Plano Starter (ate 3 usuarios)');

INSERT INTO servicos (nome, descricao, preco_unitario, custo_unitario, categoria)
SELECT 'Plano Professional (ate 15 usuarios)',
       'Acesso completo para ate 15 usuarios com dashboards ESG avancados',
       1490.00, 400.00, 'ASSINATURA'
WHERE NOT EXISTS (SELECT 1 FROM servicos WHERE nome = 'Plano Professional (ate 15 usuarios)');

INSERT INTO servicos (nome, descricao, preco_unitario, custo_unitario, categoria)
SELECT 'Plano Enterprise (usuarios ilimitados)',
       'Acesso ilimitado com integracao de dados e suporte dedicado',
       4990.00, 1200.00, 'ASSINATURA'
WHERE NOT EXISTS (SELECT 1 FROM servicos WHERE nome = 'Plano Enterprise (usuarios ilimitados)');

INSERT INTO servicos (nome, descricao, preco_unitario, custo_unitario, categoria)
SELECT 'Consultoria de Implantacao ESG',
       'Servico de consultoria especializada para implantacao de praticas ESG',
       8000.00, 2500.00, 'CONSULTORIA'
WHERE NOT EXISTS (SELECT 1 FROM servicos WHERE nome = 'Consultoria de Implantacao ESG');

INSERT INTO servicos (nome, descricao, preco_unitario, custo_unitario, categoria)
SELECT 'Relatorio ESG Sob Demanda',
       'Elaboracao de relatorio ESG personalizado conforme demanda do cliente',
       2500.00, 800.00, 'RELATORIO'
WHERE NOT EXISTS (SELECT 1 FROM servicos WHERE nome = 'Relatorio ESG Sob Demanda');

INSERT INTO servicos (nome, descricao, preco_unitario, custo_unitario, categoria)
SELECT 'Treinamento e Capacitacao ESG',
       'Programa de treinamento e capacitacao em praticas ESG para equipes',
       3500.00, 600.00, 'TREINAMENTO'
WHERE NOT EXISTS (SELECT 1 FROM servicos WHERE nome = 'Treinamento e Capacitacao ESG');

INSERT INTO projecoes_financeiras
    (ano, receita_bruta, impostos, receita_liquida, custo_mercadorias,
     despesas_operacionais, resultado_antes_ir, imposto_renda, lucro_liquido, fluxo_caixa, percentual_crescimento_vendas)
SELECT 1, 365610.00, 18281.00, 347330.00, 67800.00,
       191200.00, 88330.00, 22082.00, 66247.00, 26247.00, 0.00
WHERE NOT EXISTS (SELECT 1 FROM projecoes_financeiras WHERE ano = 1);

INSERT INTO projecoes_financeiras
    (ano, receita_bruta, impostos, receita_liquida, custo_mercadorias,
     despesas_operacionais, resultado_antes_ir, imposto_renda, lucro_liquido, fluxo_caixa, percentual_crescimento_vendas)
SELECT 2, 731220.00, 36561.00, 694659.00, 75258.00,
       248560.00, 370841.00, 92710.00, 278131.00, 279131.00, 100.00
WHERE NOT EXISTS (SELECT 1 FROM projecoes_financeiras WHERE ano = 2);

INSERT INTO projecoes_financeiras
    (ano, receita_bruta, impostos, receita_liquida, custo_mercadorias,
     despesas_operacionais, resultado_antes_ir, imposto_renda, lucro_liquido, fluxo_caixa, percentual_crescimento_vendas)
SELECT 3, 1206513.00, 60326.00, 1146187.00, 83536.00,
       285844.00, 776807.00, 194202.00, 582605.00, 583605.00, 65.00
WHERE NOT EXISTS (SELECT 1 FROM projecoes_financeiras WHERE ano = 3);

INSERT INTO projecoes_financeiras
    (ano, receita_bruta, impostos, receita_liquida, custo_mercadorias,
     despesas_operacionais, resultado_antes_ir, imposto_renda, lucro_liquido, fluxo_caixa, percentual_crescimento_vendas)
SELECT 4, 1508141.00, 75407.00, 1432734.00, 92725.00,
       300136.00, 1039873.00, 259968.00, 779904.00, 780904.00, 25.00
WHERE NOT EXISTS (SELECT 1 FROM projecoes_financeiras WHERE ano = 4);

INSERT INTO projecoes_financeiras
    (ano, receita_bruta, impostos, receita_liquida, custo_mercadorias,
     despesas_operacionais, resultado_antes_ir, imposto_renda, lucro_liquido, fluxo_caixa, percentual_crescimento_vendas)
SELECT 5, 1583548.00, 79177.00, 1504371.00, 102925.00,
       300136.00, 1101310.00, 275327.00, 825982.00, 826982.00, 5.00
WHERE NOT EXISTS (SELECT 1 FROM projecoes_financeiras WHERE ano = 5);
