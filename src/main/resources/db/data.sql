---- src/main/resources/db/data.sql
DELETE FROM pedidos_itens;
DELETE FROM pedidos;
DELETE FROM clientes;
DELETE FROM produtos;  
--
---- Inserindo dados na tabela PRODUTOS
INSERT INTO produtos (id, nome, descricao, unid, estoque, preco, imagem) VALUES
    (10, 'ARROZ' , 'ARROZ CRISTAL 5KG' , 'PC', 100, 30.00, 'C://imagens//arroz.png'),
    (11, 'FEIJAO', 'FEIJÃO CARIOCA 2KG', 'PC', 120, 7.00 , 'C://imagens//feijao.png'),
    (12, 'MILHO' , 'MILHO IMPERIAL 2KG', 'PC', 180, 6.50 , 'C://imagens//milho.png'),
    (13, 'AÇUCAR', 'AÇUCAR CRISTAL 5KG', 'PC', 200, 25.00, 'C://imagens//acucar.png'),
    (14, 'OLEO'  , 'OLEO DE SOJA SOYA' , 'LT', 320, 9.00 , 'C://imagens//oleo.png');

---- Inserindo dados na tabela CLIENTES
INSERT INTO clientes (id, cnpj, razao, endereco, bairro, cidade, uf, email, telefone) VALUES
    (1, '11.111.111/0001-01' , 'RESTAURANTE DO BREJO'     , 'RUA DA CURVA, 71'  , 'ALTO PARAISO'         , 'ITUMBIARA', 'GO', 'compras@brejo.com.br'     , '(64)3444-1949'),
    (2, '11.111.112/0001-01' , 'RESTAURANTE DO ZEZÃO'     , 'RUA CABUQUIRA, 8'  , 'CENTRO'               , 'ITUMBIARA', 'GO', 'compras@zezao.com.br'     , '(64)3444-1950'),
    (3, '11.111.113/0001-01' , 'RESTAURANTE DA ZEZÉ'      , 'RUA BRECHOLINA, 88', 'FUNDO DO PASTO'       , 'ITUMBIARA', 'GO', 'compras@brecholina.com.br', '(64)3444-1915'),
    (4, '11.111.114/0001-01' , 'RESTAURANTE DA CREMILDA'  , 'RUA DAS ANTAS, 9'  , 'BREJO BONITO'         , 'ITUMBIARA', 'GO', 'compras@antinha.com.br'   , '(64)3444-1999'),
    (5, '11.111.115/0001-01' , 'RESTAURANTE DO CACHOEIRA' , 'RUA DO GIL, 33'    , 'VIDA DOS FUNCIONARIOS', 'ITUMBIARA', 'GO', 'compras@gil.com.br'       , '(64)3444-1977');
