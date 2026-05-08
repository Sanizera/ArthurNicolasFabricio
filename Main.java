import java.util.*;
public class Main {
    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);
        Map<String, Double> precos = new HashMap<>();
        Map<String, Integer> vendas = new HashMap<>();
        Map<String, Double> vendaT = new HashMap<>();
        int trans = 0;


        while (true) {
            println("_________________________________________________________");
            println("Digite 1 para cadastrar produto.");
            println("Digite 2 para atualizar preço.");
            println("Digite 3 para registrar venda.");
            println("Digite 4 para listar produtos.");
            println("Digite 5 para exibir produto mais vendido.");
            println("Digite 6 para exibir produto com a maior receita.");
            println("Digite 7 para exibir farturamento total.");
            println("Digite 8 para exibir total de transações");
            println("Digite 9 para exibir ticket médio.");
            println("Digite 0 para encerrar programa.");
            print("Digite a opção: ");
            String entrada = leitor.nextLine();
            int acao;
            try {
                acao = Integer.parseInt(entrada);
            } catch (Exception e) {
                println("Ação inválida.");
                continue;
            }
            if(acao == 0)break;

            switch (acao) {
                case 1: 
                    cadastro(precos, vendas, vendaT, leitor);

                    break;
                case 2:
                    precos.forEach((chave, preco) -> println(chave+": R$"+ preco ));
                    atualizar(precos, leitor);
                    break;
                case 3:
                    trans = registrar(precos, vendas, vendaT, trans, leitor);
                    break;
                case 4:
                    if(!precos.isEmpty()){
                        precos.forEach((chave, preco) -> println(chave+": R$"+ preco + " Vendas: "+ vendas.get(chave)));
                    }else{
                        println("Nenhum produto cadastrado");
                    }
                    break;
                case 5:
                    maisVendas(vendas);
                    break;
                case 6:
                    maisReceita(vendaT);
                    break;
                case 7:
                    println("Faturamento total: R$"+ fatTotal(vendaT));
                    break;
                case 8:
                    println("Total de transações: "+ trans);
                    break;
                case 9:
                    println("Ticket médio: "+ fatTotal(vendaT)/ trans);
                    break;
                default:
                    break;
            }

            
        }

        leitor.close();    
    
    }

    static void cadastro(Map<String, Double> precos, Map<String, Integer> vendas,Map<String, Double>vendaT, Scanner leitor){
        while (true) {
            print("Digite o nome do produto para cadastrar, ou digite 'sair': ");
            String produto = leitor.nextLine().trim();
            if(produto.isBlank())continue;
            if(precos.containsKey(produto)){
                println("Produto já cadastrado");
                continue;
            }
            if(produto.equals("sair"))break;
            print("Digite o valor do produto: ");
            double valor = leitor.nextDouble();
            leitor.nextLine();
            precos.put(produto,valor);
            vendas.put(produto,0);
            vendaT.put(produto,0.0);
            println("Produto cadastrado com sucesso.");
        }
    }

    static void atualizar(Map<String, Double> precos, Scanner leitor){
        while (true) {
            print("Digite o nome do produto para atualizar, ou digite 'sair': ");
            String produto = leitor.nextLine().trim();
            if(produto.isBlank())continue;
            if(produto.equals("sair"))break;
            if(!precos.containsKey(produto)){
                println("Produto não encontrado.");
                continue;
            }
            print("Digite o novo valor do produto: ");
            double valor = leitor.nextDouble();
            precos.put(produto,valor);
            leitor.nextLine();
            println("Preço do produto '"+ produto +"' atualizado com sucesso.");
        }
    }

    static int registrar(Map<String, Double> precos, Map<String, Integer>vendas, Map<String,Double>vendaT,int trans, Scanner leitor){
        while (true) {
            print("Digite o nome do produto para registar a venda, ou digite 'sair': ");
            String produto = leitor.nextLine().trim();
            if(produto.isBlank())continue;
            if(produto.equals("sair"))break;
            if(!precos.containsKey(produto)){
                println("Produto não encontrado.");
                continue;
            }
            print("Digite a quantidade de produtos vendidos: ");
            int venda = leitor.nextInt();
            leitor.nextLine();

            vendas.put(produto, vendas.get(produto) + venda);
            vendaT.put(produto, vendaT.get(produto) + precos.get(produto) * venda);
           
        }
        println("Transação realizada com sucesso");
        trans ++;
        return trans;
    }

    static void maisVendas (Map<String, Integer>vendas){
        String produto = null;
        int maior = 0;
        for(String i:vendas.keySet()){
            if(vendas.get(i) > maior){
                maior = vendas.get(i);
                produto = i; 
            }
        }
        if(maior == 0){
            println("Nenhum produto vendido.");
            return;
        }
        println("Produto mais vendido: "+ produto +" unidades vendidas: "+ maior);
    }

    static void maisReceita (Map<String, Double>vendaT){
        String produto = null;
        double maior = 0.0;
        for(String i:vendaT.keySet()){
            if(vendaT.get(i) > maior){
                maior = vendaT.get(i);
                produto = i; 
            }
        }
        if(maior == 0.0){
            println("Nenhum produto vendido.");
            return;
        }
        println("Produto com maior receita: "+ produto +" valor total: R$"+ maior);
    }

    static double fatTotal (Map<String, Double>vendaT){

        double soma = 0.0;
        for(String i:vendaT.keySet()){
            soma += vendaT.get(i);
        }
        if(soma == 0.0){
            println("Nenhum produto vendido.");
            return soma;
        }
        return soma;
    }


    static void print(Object x){
        System.out.print(x);
    }
    
    static void println(Object x){
        System.out.println(x);
    }


}
